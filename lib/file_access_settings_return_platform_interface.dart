import 'package:plugin_platform_interface/plugin_platform_interface.dart';

import 'file_access_settings_return_method_channel.dart';

abstract class FileAccessSettingsReturnPlatform extends PlatformInterface {
  FileAccessSettingsReturnPlatform() : super(token: _token);

  static final Object _token = Object();

  static FileAccessSettingsReturnPlatform _instance = MethodChannelFileAccessSettingsReturn();

  static FileAccessSettingsReturnPlatform get instance => _instance;

  static set instance(FileAccessSettingsReturnPlatform instance) {
    PlatformInterface.verifyToken(instance, _token);
    _instance = instance;
  }

  Future<bool> hasStoragePermission() {
    throw UnimplementedError('hasStoragePermission() has not been implemented.');
  }

  Future<void> notifyEnterPermissionPage() {
    throw UnimplementedError('notifyEnterPermissionPage() has not been implemented.');
  }

  Future<void> cancelPermissionPolling() {
    throw UnimplementedError('cancelPermissionPolling() has not been implemented.');
  }
}
