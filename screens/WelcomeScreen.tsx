import React from "react";
import { View, Text, StyleSheet, Pressable, Image } from "react-native";
import { NativeStackNavigationProp } from "@react-navigation/native-stack";
import { useNavigation } from "@react-navigation/native";

type NavigatorParamList = {
  Welcome: undefined;
  Home: undefined;
  History: undefined;
};

type WelcomeScreenNavigationProp = NativeStackNavigationProp<
  NavigatorParamList,
  "Welcome"
>;

const WelcomeScreen = () => {
  const navigation = useNavigation<WelcomeScreenNavigationProp>();

  return (
    <View style={styles.container}>
      <Image
        source={require("../assets/logo.png")}
        style={styles.logo}
      />
      <Text style={styles.title}>Welcome to Mood Tracker</Text>
      <Text style={styles.subtitle}>
        Keep track of your daily moods, add notes, and reflect on your journey.
      </Text>

      <Pressable
        style={styles.button}
        onPress={() => navigation.replace("Home")}
      >
        <Text style={styles.buttonText}>Get Started</Text>
      </Pressable>
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: "#F7F4F2",
    justifyContent: "center",
    alignItems: "center",
    padding: 24,
  },
  logo: {
    width: 140,
    height: 140,
    marginBottom: 24,
    borderRadius: 70,
  },
  title: {
    fontSize: 28,
    fontWeight: "700",
    color: "#2D2D2D",
    marginBottom: 12,
    textAlign: "center",
  },
  subtitle: {
    fontSize: 16,
    color: "#6B7280",
    textAlign: "center",
    marginBottom: 40,
    lineHeight: 22,
  },
  button: {
    backgroundColor: "#3B82F6",
    paddingVertical: 16,
    paddingHorizontal: 32,
    borderRadius: 12,
    elevation: 4,
  },
  buttonText: {
    color: "#FFFFFF",
    fontSize: 18,
    fontWeight: "700",
  },
});

export default WelcomeScreen;
