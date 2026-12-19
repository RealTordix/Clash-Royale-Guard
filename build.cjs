const windows = process.platform === 'win32'
const result = require('node:child_process').spawnSync(
  windows ? 'cmd.exe' : 'sh',
  windows ? ['/c','gradlew.bat',':app:assembleDebug'] : ['gradlew',':app:assembleDebug'],
  { cwd:'android', stdio:'inherit' }
)
if (result.error) throw result.error
process.exitCode = result.status ?? 1
