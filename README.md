# Bookmarks Web App — Scala bookmark to-do list app reference implementation

**Bookmarks Web App** is Apache-2.0-licensed and fully open-source: a bookmark to-do list app written in Scala that you can run, modify, and ship commercially without restrictions. A self-contained Scala/Akka HTTP web application for managing bookmarks, using an embedded H2 database and server-side Twirl templates. Grab Bookmarks Web App from this repo and self-host it, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala) — the platform grants full rebrand rights on every change.


[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Scala-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Bookmarks Web App — bookmark to-do list app](.github/media/poster.png)

![Bookmarks Web App demo — bookmark to-do list app built with Scala](.github/media/hero_flagship.gif)

▶ **[Full demo walkthrough](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala)** — watch it on the project page · [download MP4](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Bookmarks Web App to-do list app screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Bookmarks Web App to-do list app screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Bookmarks Web App to-do list app screenshot 3"/>

## Features

- View bookmark list
- Add a bookmark
- Filter bookmarks by tag

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

## Usage guide

Once the application is running (see [INSTALL.md](INSTALL.md)), you can interact with it through a web browser.

### Starting the App

```bash
sbt run
```

The server starts on `http://0.0.0.0:8080`. Open your browser and navigate to [http://localhost:8080](http://localhost:8080).

### Screens & Navigation

#### Bookmark List

The home page displays all bookmarks. Pre‑seeded bookmarks are shown initially. You can filter the list by entering a tag in the filter field.

#### Add Bookmark

Click the "Add" link or navigate to the add form. Fill in the title, URL, and one or more tags, then submit. The new bookmark will appear in the list.

### Notes

- This is a pure HTML application; there is no JSON REST API.
- The interface is intentionally simple – it uses form submissions and full page reloads.

_Full guide: [`USAGE.md`](USAGE.md)_

## Architecture

A self-contained Scala project (87 files): top-level directories include `data/`, `project/`, `src/`. Kick off `./install.sh` to pull packages and seed the database, then the app is up. Installation walkthrough: [`INSTALL.md`](INSTALL.md).

## FAQ

### What does it take to self-host Bookmarks Web App?

Everything you need ships in this repo: clone it, run `./install.sh` to install dependencies and seed demo data, then follow [`INSTALL.md`](INSTALL.md) to start it. No external services required.

### How can I customize Bookmarks Web App without editing code?

[cenius.ai](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala) handles the implementation. Tell it what you want in everyday words, pick up the updated build. No coding needed.

### What is Bookmarks Web App built with?

Powered by Scala. This repo is the real thing — full source, seed data, and all — ready to clone and start up. Highlights include view bookmark list.

### What license does Bookmarks Web App use?

It is. Apache-2.0 licensing means you can build a product on it, sell it, or use it inside a company with no fees. Details: [LICENSE](LICENSE).

### Is it possible to white-label Bookmarks Web App for a client?

Rebranding is straightforward under the MIT license — change what you want in the source. Or [open it on cenius.ai](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala): the platform handles the changes and grants full rebrand rights on the result.

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Bookmarks Web App on the marketplace](https://cenius.ai/marketplace/p/bookmarks-web-app-2?ref=gh&utm_campaign=bookmarks-web-app-scala) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
