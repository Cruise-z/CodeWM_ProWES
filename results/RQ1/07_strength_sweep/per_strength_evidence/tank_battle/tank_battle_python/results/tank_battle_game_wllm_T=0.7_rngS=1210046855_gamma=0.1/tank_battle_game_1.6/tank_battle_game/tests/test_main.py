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
    """Test that the Game class can be initialized with default components."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_returns_string():
    """Test that the game run method returns a string status."""
    game = Game()
    
    # Mock the state to immediately end the game to avoid infinite loop
    # We'll patch the is_game_over method to return True immediately
    original_is_game_over = game._state.is_game_over
    
    def mock_is_game_over():
        return True
    
    game._state.is_game_over = mock_is_game_over
    
    # Run the game and verify it returns a string
    result = game.run()
    
    # Restore original method
    game._state.is_game_over = original_is_game_over
    
    assert isinstance(result, str)


def test_tank_movement():
    """Test that tank movement updates position correctly."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_position = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    new_position = tank.get_position()
    
    assert new_position != initial_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_projectile_interaction():
    """Test that projectile interaction with tank works correctly."""
    tank = Tank(position=(10.0, 10.0))
    projectile = Projectile(position=(15.0, 15.0))  # Close enough to trigger hit
    
    # Before interaction, projectile should be active
    assert projectile.get_active() is True
    
    # Interact projectile with tank
    projectile.interact(tank)
    
    # After interaction, projectile should be inactive (hit)
    assert projectile.get_active() is False


def test_collision_detection():
    """Test that collision detection works with close proximity."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(9.0, 0.0))  # Within collision threshold
    
    collision = Collision()
    
    # Detect collision
    result = collision.detect(tank, projectile)
    
    # Should detect collision
    assert result is not None
    assert isinstance(result, tuple)
    assert len(result) == 2


def test_game_state_update():
    """Test that game state updates correctly after collision."""
    state = State(max_rounds=100)
    
    # Initialize state
    state.initialize()
    
    # Update state with a collision result
    collision_result = (50.0, 50.0)
    state.update(collision_result)
    
    # Verify game over flag is set
    assert state.is_game_over() is True
    assert state.get_game_status() == "collision_detected"
    assert state.get_winner() == "tank"


def test_game_with_custom_components():
    """Test that Game can be initialized with custom components."""
    custom_tank = Tank(position=(100.0, 100.0))
    custom_projectile = Projectile(position=(200.0, 200.0))
    custom_collision = Collision(collision_threshold=50.0)
    custom_state = State(max_rounds=500)
    
    game = Game(
        tank=custom_tank,
        projectile=custom_projectile,
        collision=custom_collision,
        state=custom_state
    )
    
    # Verify custom components are used
    assert game._tank is custom_tank
    assert game._projectile is custom_projectile
    assert game._collision is custom_collision
    assert game._state is custom_state