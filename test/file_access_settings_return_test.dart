// import 'package:flutter_test/flutter_test.dart';
// import 'package:file_access_settings_return/file_access_settings_return.dart';
// import 'package:file_access_settings_return/file_access_settings_return_platform_interface.dart';
// import 'package:file_access_settings_return/file_access_settings_return_method_channel.dart';
// import 'package:plugin_platform_interface/plugin_platform_interface.dart';
//
// class MockFileAccessSettingsReturnPlatform
//     with MockPlatformInterfaceMixin
//     implements FileAccessSettingsReturnPlatform {
//
//   @override
//   Future<String?> getPlatformVersion() => Future.value('42');
// }
//
// void main() {
//   final FileAccessSettingsReturnPlatform initialPlatform = FileAccessSettingsReturnPlatform.instance;
//
//   test('$MethodChannelFileAccessSettingsReturn is the default instance', () {
//     expect(initialPlatform, isInstanceOf<MethodChannelFileAccessSettingsReturn>());
//   });
//
//   test('getPlatformVersion', () async {
//     FileAccessSettingsReturn fileAccessSettingsReturnPlugin = FileAccessSettingsReturn();
//     MockFileAccessSettingsReturnPlatform fakePlatform = MockFileAccessSettingsReturnPlatform();
//     FileAccessSettingsReturnPlatform.instance = fakePlatform;
//
//     expect(await fileAccessSettingsReturnPlugin.getPlatformVersion(), '42');
//   });
// }
