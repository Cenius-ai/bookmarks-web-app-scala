# Installation & Setup

## 1. Prerequisites

- **Java Development Kit (JDK)** – version 8 or later is required by sbt.
- **sbt** – the Scala build tool. Download from [https://www.scala-sbt.org/download.html](https://www.scala-sbt.org/download.html) or use your package manager.

## 2. Get the Code

Clone the repository or download the source code to your local machine.

## 3. Compile the Project

Run the provided installation script, or compile manually with sbt:

```bash
./install.sh
```

This executes `sbt compile` and exits. Alternatively, run:

```bash
sbt compile
```

## 4. Environment Variables (Optional)

Set any desired environment variables before starting the application. Refer to the [README](README.md#environment-variables) for a list. Example:

```bash
export FNAME="Arial"
export URLS="http://example.com,http://scala-lang.org"
```

## 5. Database

The application uses an embedded H2 database stored in the `data/` directory. No external database server is required. The file `data/bookmarks.mv.db` is included in the repository and will be created automatically if it does not exist.

## 6. Run the Development Server

Start the application with:

```bash
sbt run
```

The server will listen on `http://0.0.0.0:8080`.

## 7. Testing

No test command is provided.

## 8. Production Build

There is no predefined production build command. You can package the project using sbt plugins (e.g., `sbt-assembly`) to create a standalone JAR file.

## 9. Troubleshooting

- **sbt fails to start:** Ensure a supported JDK is installed and the `sbt` launcher has the correct permissions. Check your network connection; sbt downloads dependencies on first run.
- **Compilation errors:** Make sure you are in the project root directory. Verify that `build.sbt` and the `project/` directory are present.
- **Port already in use:** Change the port by setting the appropriate environment variable or modifying the application code (default is `8080`).