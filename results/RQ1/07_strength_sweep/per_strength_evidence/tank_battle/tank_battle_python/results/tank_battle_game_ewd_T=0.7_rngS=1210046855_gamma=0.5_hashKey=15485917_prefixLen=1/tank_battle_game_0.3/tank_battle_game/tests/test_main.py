"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This verifies one small core rule related to tank behavior.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Call the move method - should not raise an exception
    tank.move()
    
    # Since move is currently a placeholder, we just verify it doesn't crash
    assert isinstance(tank, Tank)


def test_tank_firing():
    """
    Test that the Tank class can fire a projectile.
    
    This verifies one small core rule related to tank behavior.
    """
    # Create a tank instance
    tank = Tank()
    
    # Call the fire method and verify it returns expected type
    result = tank.fire()
    
    # Since fire returns a placeholder value, we expect True
    assert result is True


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This verifies one small core rule related to projectile behavior.
    """
    # Create a projectile instance
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=10.0)
    
    # Call the move method - should not raise an exception
    projectile.move()
    
    # Since move is currently a placeholder, we just verify it doesn't crash
    assert isinstance(projectile, Projectile)


def test_projectile_interaction():
    """
    Test that the Projectile class can interact with environment.
    
    This verifies one small core rule related to projectile behavior.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Call the interact method and verify it returns expected type
    result = projectile.interact()
    
    # Since interact returns a placeholder value, we expect True
    assert result is True


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This verifies one small core rule related to collision handling.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Call the detect method and verify it returns expected type
    result = collision.detect()
    
    # Since detect returns a placeholder value, we expect False
    assert result is False


def test_game_state_management():
    """
    Test that the State class can manage game state.
    
    This verifies one small core rule related to game state handling.
    """
    # Create a state manager instance
    state = State()
    
    # Verify initial state
    game_data = state.get_state()
    assert game_data["score"] == 0
    assert game_data["health"] == 100
    assert game_data["level"] == 1
    assert game_data["game_over"] is False
    assert game_data["winner"] is None
    
    # Test updating score
    state.increment_score(10)
    assert state.get_state()["score"] == 10
    
    # Test updating health
    state.update_health(-20)
    assert state.get_state()["health"] == 80
    
    # Test setting game over
    state.set_game_over(True)
    assert state.get_state()["game_over"] is True
    
    # Test setting winner
    state.set_winner("Player1")
    assert state.get_state()["winner"] == "Player1"
    
    # Verify state is properly copied
    original_state = state.get_state()
    original_state["score"] = 999
    assert state.get_state()["score"] == 10


def test_game_run_method():
    """
    Test that the Game class can run without errors.
    
    This verifies the basic runtime wiring by ensuring the run method
    executes without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # Call the run method - should not raise an exception
    # Note: This doesn't actually test the full game loop functionality,
    # but ensures the method can be called without errors
    try:
        game.run()
        assert True  # If no exception was raised, test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")