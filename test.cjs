const assert = require('node:assert/strict')
const elements = {}
global.document = {
  getElementById: id => elements[id] ??= {},
  addEventListener() {}
}
let vpn = false, calls = 0
global.window = {Capacitor:{Plugins:{Guard:{
  status: async () => ({vpn}),
  launch: async () => { if (++calls === 1) throw {code:'MISSING'} },
  settings: async () => { elements.opened = true },
  exit: async () => { elements.exited = true }
}}}}
global.setInterval = fn => { global.refresh = fn }
require('./www/app.js')
setImmediate(async () => {
  const {check, play, status, settings, exit, error} = elements
  function confirm() { check.checked = true; check.onchange() }
  assert.equal(status.className,'off')
  assert(play.disabled)
  await play.onclick()
  assert.equal(calls,0)
  confirm()
  assert(!play.disabled)
  vpn = true
  await play.onclick()
  assert.equal(calls,0)
  assert.equal(status.className,'on')
  assert(play.disabled)
  confirm()
  await play.onclick()
  assert.match(error.textContent,/پیدا نشد/)
  confirm()
  await play.onclick()
  assert.equal(calls,2)
  await settings.onclick()
  await exit.onclick()
  assert(elements.opened && elements.exited)
  console.log('Guard logic OK')
})
