#!/bin/bash
cd ~/cloudice-api
nohup java -jar target/cloudice-0.0.1-SNAPSHOT.jar > app.log 2>&1 &
echo "API iniciada! PID: $!"
echo "Para ver logs: tail -f ~/cloudice-api/app.log"
