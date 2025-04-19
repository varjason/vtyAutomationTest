@Echo off
REM ***************************************************************************
REM Created by: Allen Wong
REM Created date: 2024-10-28
REM ***************************************************************************
Echo NOTE:
Echo This script is design to collect SSID info.
Echo Please connect to desinated WiFi SSID before continue running the script.

setlocal
	REM get the date
	REM use findstr to strip blank lines from wmic output
	For /f "usebackq skip=1 tokens=1-3" %%g in (`wmic Path Win32_LocalTime Get Day^,Month^,Year ^| findstr /r /v "^$"`) do (
	  set _day=00%%g
	  set _month=00%%h
	  set _year=%%i
	  )
	REM pad day and month with leading zeros
	Set _month=%_month:~-2%
	Set _day=%_day:~-2%
	REM get day of the week
	For /f %%k in ('powershell ^(get-date^).DayOfWeek') do (
	  set _dow=%%k
	  )
	REM output format required is DD-MM-YYYY_weekday
	REM Echo %_day%-%_month%-%_year%_%_dow%
	Set _OutputDate=%_year%-%_month%-%_day%

	netsh wlan show interfaces | findstr /C:"SSID" > "%USERPROFILE%\Desktop\%username%_%_OutputDate%_WiFi.tmp"
	Type "%USERPROFILE%\Desktop\%username%_%_OutputDate%_WiFi.tmp"
	Copy /Y "%USERPROFILE%\Desktop\%username%_%_OutputDate%_WiFi.tmp" "%USERPROFILE%\Desktop\%username%_%_OutputDate%_WiFi.txt"
	Del "%USERPROFILE%\Desktop\%username%_%_OutputDate%_WiFi.tmp"

	Pause
endlocal
