import 'file_access_settings_return_platform_interface.dart';

class FileAccessSettingsReturn {
  /// Check if the app has file storage permission.
  /// On Android 11+, checks for "All files access" permission.
  /// On Android 10 and below, checks for READ/WRITE_EXTERNAL_STORAGE.
  Future<bool> hasStoragePermission() {
    return FileAccessSettingsReturnPlatform.instance.hasStoragePermission();
  }

  /// Call this before navigating to system permission settings.
  /// Starts polling for permission changes and will bring the app
  /// back to foreground once permission is granted.
  Future<void> notifyEnterPermissionPage() {
    return FileAccessSettingsReturnPlatform.instance.notifyEnterPermissionPage();
  }

  /// Cancel the permission polling.
  /// Call this when the user cancels the permission flow or when
  /// the page is disposed.
  Future<void> cancelPermissionPolling() {
    return FileAccessSettingsReturnPlatform.instance.cancelPermissionPolling();
  }
}
