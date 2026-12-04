QT += network

HEADERS += \
# Models
    $${PWD}/OAIArchivedMinecraftVersionInfo.h \
    $${PWD}/OAIAssetIndex.h \
    $${PWD}/OAILibrary.h \
    $${PWD}/OAIOldSnapshot.h \
    $${PWD}/OAIOldSnapshotsManifest.h \
# APIs
    $${PWD}/OAIDefaultApi.h \
# Others
    $${PWD}/OAIHelpers.h \
    $${PWD}/OAIHttpRequest.h \
    $${PWD}/OAIObject.h \
    $${PWD}/OAIEnum.h \
    $${PWD}/OAIHttpFileElement.h \
    $${PWD}/OAIServerConfiguration.h \
    $${PWD}/OAIServerVariable.h \
    $${PWD}/OAIOauth.h

SOURCES += \
# Models
    $${PWD}/OAIArchivedMinecraftVersionInfo.cpp \
    $${PWD}/OAIAssetIndex.cpp \
    $${PWD}/OAILibrary.cpp \
    $${PWD}/OAIOldSnapshot.cpp \
    $${PWD}/OAIOldSnapshotsManifest.cpp \
# APIs
    $${PWD}/OAIDefaultApi.cpp \
# Others
    $${PWD}/OAIHelpers.cpp \
    $${PWD}/OAIHttpRequest.cpp \
    $${PWD}/OAIHttpFileElement.cpp \
    $${PWD}/OAIOauth.cpp
