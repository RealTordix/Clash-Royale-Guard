const guard = window.Capacitor?.Plugins?.Guard
const byId = id => document.getElementById(id)
const check = byId('check'), play = byId('play'), badge = byId('status')
const error = byId('error')
let last, busy = false
function reset() {
  check.checked = false
  play.disabled = true
}
async function refresh() {
  let vpn
  try { vpn = (await guard.status()).vpn } catch { vpn = null }
  if (vpn !== last) reset()
  last = vpn
  badge.className = vpn ? 'on' : 'off'
  badge.textContent = vpn === null ? 'بررسی وضعیت VPN ممکن نشد. اتصال را دستی بررسی کنید.' :
    vpn ? 'VPN سیستمی فعال شناسایی شد' : 'هشدار: VPN فعال نیست! احتمال لو رفتن IP اصلی وجود دارد'
}
check.onchange = () => { play.disabled = busy || !check.checked }
play.onclick = async () => {
  if (busy || !check.checked) return
  busy = play.disabled = true
  error.textContent = ''
  try {
    await refresh()
    if (check.checked && !document.hidden) await guard.launch({confirmed:true})
  } catch (e) {
    error.textContent = e.code === 'MISSING' ? 'بازی Clash Royale پیدا نشد. نصب بودن بازی را بررسی کنید.' : 'اجرای بازی ممکن نشد.'
  } finally {
    busy = false
    reset()
  }
}
byId('settings').onclick = async () => {
  reset()
  error.textContent = ''
  try { await guard.settings() } catch { error.textContent = 'تنظیمات VPN را از تنظیمات گوشی باز کنید.' }
}
byId('exit').onclick = async () => {
  reset()
  try { await guard.exit() } catch { error.textContent = 'برای خروج از دکمه بازگشت استفاده کنید.' }
}
document.addEventListener('visibilitychange', () => {
  reset()
  if (!document.hidden) refresh()
})
document.addEventListener('pause', reset)
document.addEventListener('resume', refresh)
setInterval(() => { if (!document.hidden && !busy) refresh() }, 2000)
reset()
refresh()
