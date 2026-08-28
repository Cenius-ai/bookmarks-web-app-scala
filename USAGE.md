# Usage

Once the application is running (see [INSTALL.md](INSTALL.md)), you can interact with it through a web browser.

## Starting the App

```bash
sbt run
```

The server starts on `http://0.0.0.0:8080`. Open your browser and navigate to [http://localhost:8080](http://localhost:8080).

## Screens & Navigation

### Bookmark List

The home page displays all bookmarks. Pre‑seeded bookmarks are shown initially. You can filter the list by entering a tag in the filter field.

### Add Bookmark

Click the "Add" link or navigate to the add form. Fill in the title, URL, and one or more tags, then submit. The new bookmark will appear in the list.

## Notes

- This is a pure HTML application; there is no JSON REST API.
- The interface is intentionally simple – it uses form submissions and full page reloads.