@echo off
echo Testing connection to backend...

echo.
echo Testing health endpoint:
curl -X GET "http://localhost:8081/api/test/health" -H "Content-Type: application/json"
if %errorlevel% neq 0 (
    echo Connection to health endpoint failed
) else (
    echo Health endpoint test completed
)

echo.
echo Testing pending users endpoint:
curl -X GET "http://localhost:8081/api/test/pending-users" -H "Content-Type: application/json"
if %errorlevel% neq 0 (
    echo Connection to pending users endpoint failed
) else (
    echo Pending users endpoint test completed
)

echo.
echo Connection test completed
pause