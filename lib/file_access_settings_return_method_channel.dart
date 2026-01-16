import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';

import 'file_access_settings_return_platform_interface.dart';

class MethodChannelFileAccessSettingsReturn extends FileAccessSettingsReturnPlatform {
  @visibleForTesting
  final methodChannel = const MethodChannel('file_access_settings_return');

  @override
  Future<bool> hasStoragePermission() async {
    final result = await methodChannel.invokeMethod<bool>('hasStoragePermission');
    return result ?? false;
  }

  @override
  Future<void> notifyEnterPermissionPage() async {
    await methodChannel.invokeMethod<void>('notifyEnterPermissionPage');
  }

  @override
  Future<void> cancelPermissionPolling() async {
    await methodChannel.invokeMethod<void>('cancelPermissionPolling');
  }
}
