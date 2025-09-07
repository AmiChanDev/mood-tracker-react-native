import React, { useEffect } from "react";
import { View, Text, StyleSheet, Image } from "react-native";
import { NativeStackNavigationProp } from "@react-navigation/native-stack";
import { useNavigation } from "@react-navigation/native";

type NavigatorParamList = {
    Splash: undefined;
    Home: undefined;
    History: undefined;
    Welcome: undefined;
};

type SplashScreenNavigationProp = NativeStackNavigationProp<
    NavigatorParamList,
    "Splash"
>;

const SplashScreen = () => {
    const navigation = useNavigation<SplashScreenNavigationProp>();

    useEffect(() => {
        const timer = setTimeout(() => {
            navigation.replace("Welcome"); //3s
        }, 2000);

        return () => clearTimeout(timer);
    }, [navigation]);


    return (
        <View style={styles.container}>
            <Image
                source={require("../assets/logo.png")}
                style={styles.logo}
            />
            <Text style={styles.title}>Mood Tracker</Text>
        </View>
    );
};

const styles = StyleSheet.create({
    container: {
        flex: 1,
        backgroundColor: "#ffffffff",
        justifyContent: "center",
        alignItems: "center",
    },
    logo: {
        width: 120,
        height: 120,
        marginBottom: 20,
        borderRadius: 60,
    },
    title: {
        fontSize: 28,
        fontWeight: "700",
        color: "#000000ff",
    },
});

export default SplashScreen;
