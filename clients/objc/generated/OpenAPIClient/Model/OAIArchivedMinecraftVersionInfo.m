#import "OAIArchivedMinecraftVersionInfo.h"

@implementation OAIArchivedMinecraftVersionInfo

- (instancetype)init {
  self = [super init];
  if (self) {
    // initialize property's default value, if any
    
  }
  return self;
}


/**
 * Maps json key to property name.
 * This method is used by `JSONModel`.
 */
+ (JSONKeyMapper *)keyMapper {
  return [[JSONKeyMapper alloc] initWithModelToJSONDictionary:@{ @"_id": @"id", @"type": @"type", @"time": @"time", @"releaseTime": @"releaseTime", @"assets": @"assets", @"assetIndex": @"assetIndex", @"mainClass": @"mainClass", @"minecraftArguments": @"minecraftArguments", @"minimumLauncherVersion": @"minimumLauncherVersion", @"libraries": @"libraries" }];
}

/**
 * Indicates whether the property with the given name is optional.
 * If `propertyName` is optional, then return `YES`, otherwise return `NO`.
 * This method is used by `JSONModel`.
 */
+ (BOOL)propertyIsOptional:(NSString *)propertyName {

  NSArray *optionalProperties = @[@"_id", @"type", @"time", @"releaseTime", @"assets", @"assetIndex", @"mainClass", @"minecraftArguments", @"minimumLauncherVersion", @"libraries"];
  return [optionalProperties containsObject:propertyName];
}

@end
