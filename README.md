# No Super Secret Settings

[中文](#中文) | [English](#english)

Minecraft 1.8.9 · Fabric Loader + Ornithe (Feather mappings) · client only

> Unofficial mod made for the OneClient 1.8.9 Fabric instance. Not affiliated with Polyfrost or OneClient.
> 非官方模組，為 OneClient 1.8.9 Fabric 製作，與 Polyfrost / OneClient 無關。

---

## 中文

移除原版 ESC → 選項畫面中的 **「Super Secret Settings...」** 按鈕。這個按鈕按下去會隨機套用一個後製著色器，很容易誤觸。

### 安裝

1. 從 [Releases](../../releases) 下載 `no-super-secret-settings-<版本>+mc1.8.9.jar`。
2. 放進實例的 `mods` 資料夾。OneClient 的位置是 `%APPDATA%\Polyfrost\OneClient\clusters\1.8.9 Fabric\mods`。
3. 重新啟動遊戲。

只需要 Fabric Loader，不依賴其他模組，也沒有設定檔。

### 編譯

Gradle 需要 Java 25 才能執行，模組本身編譯成 Java 8：

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-25.0.2"
.\gradlew build
```

輸出在 `build/libs/`。

---

## English

Removes the vanilla **"Super Secret Settings..."** button from ESC → Options. The
button applies a random post-processing shader and is easy to click by accident.

### Install

1. Download `no-super-secret-settings-<version>+mc1.8.9.jar` from [Releases](../../releases).
2. Put it in the instance's `mods` folder. For OneClient that is `%APPDATA%\Polyfrost\OneClient\clusters\1.8.9 Fabric\mods`.
3. Restart the game.

Only Fabric Loader is required. There are no other dependencies and no config.

### Build

Gradle needs Java 25 to run. The mod itself is compiled to Java 8:

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-25.0.2"
.\gradlew build
```

The jar is written to `build/libs/`.

## License

[MIT](LICENSE)
