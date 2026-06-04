# AsteroidsFX
Build the game: Run `mvn clean install -DskipTests`.

Play the game: Run `mvn exec:exec -N`.

WebScore microservice: Run `mvn spring-boot:run` from the WebScore directory, then go to http://localhost:8080/.

## VS Code Configuration
Add these configurations and tasks to the '.vscode' directory in the root to have convenient debugging of the entire Maven project (with all modules running).

### Configurations
- **Debug (Maven)** - Start the project and attach the debugger.
- **Debug (Clean Maven)** - Clean the project and install dependencies. Then start the project and attach the debugger.

**launch.json**
```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Debug (Attach)",
            "request": "attach",
            "hostName": "localhost",
            "port": 8000
        },
        {
            "type": "java",
            "name": "Debug (Maven No Build)",
            "request": "attach",
            "hostName": "localhost",
            "port": 8000,
            "preLaunchTask": "mvnexec"
        },
        {
            "type": "java",
            "name": "Debug (Maven Build)",
            "request": "attach",
            "hostName": "localhost",
            "port": 8000,
            "preLaunchTask": "mvnexecinstall"
        },
        {
            "type": "java",
            "name": "Debug (Maven Clean Build)",
            "request": "attach",
            "hostName": "localhost",
            "port": 8000,
            "preLaunchTask": "mvnexeccleaninstall"
        }
    ]
}

```

**tasks.json**
```json
{
    "version": "2.0.0",
    "tasks": [
        {
            "label": "mvninstall",
            "type": "shell",
            "command": "mvn",
            "args": ["install", "-DskipTests"]
        },
        {
            "label": "mvncleaninstall",
            "type": "shell",
            "command": "mvn",
            "args": ["clean", "install", "-DskipTests"]
        },
        {
            "label": "mvnexec",
            "type": "shell",
            "command": "mvn",
            "args": ["exec:exec"],
            "isBackground": true,
            "problemMatcher": [
                {
                    "pattern": [
                        {
                            "regexp": ".",
                            "file": 1,
                            "location": 2,
                            "message": 3
                        }
                    ],
                    "background": {
                        "activeOnStart": true,
                        "beginsPattern": ".",
                        "endsPattern": "Listening for transport dt_socket at address:",
                    }
                }
            ]
        },
        {
            "label": "mvnexecinstall",
            "type": "shell",
            "dependsOrder": "sequence",
            "dependsOn": [
                "mvninstall",
                "mvnexec"
            ]
        },
        {
            "label": "mvnexeccleaninstall",
            "type": "shell",
            "dependsOrder": "sequence",
            "dependsOn": [
                "mvncleaninstall",
                "mvnexec"
            ]
        },
    ]
}
```
