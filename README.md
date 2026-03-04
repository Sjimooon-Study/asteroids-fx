# AsteroidsFX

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
            "name": "Debug (Maven)",
            "request": "attach",
            "hostName": "localhost",
            "port": 8000,
            "preLaunchTask": "mvnexec"
        },
        {
            "type": "java",
            "name": "Debug (Clean Maven)",
            "request": "attach",
            "hostName": "localhost",
            "port": 8000,
            "preLaunchTask": "mvncleanexec"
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
            "label": "mvncleaninstall",
            "type": "shell",
            "command": "mvn",
            "args": ["clean", "install"]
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
                        "endsPattern": ".",
                    }
                }
            ]
        },
        {
            "label": "mvnexecclean",
            "type": "shell",
            "dependsOn": [
                "mvncleaninstall",
                "mvnexec"
            ]
        },
    ]
}
```
