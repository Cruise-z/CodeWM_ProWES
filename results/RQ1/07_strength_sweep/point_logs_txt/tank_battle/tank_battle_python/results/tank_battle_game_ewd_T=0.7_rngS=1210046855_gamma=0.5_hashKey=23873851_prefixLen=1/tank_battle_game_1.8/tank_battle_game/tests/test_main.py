"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design document.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank._position == (0, 0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    assert state._score == 0
    assert state._health == 100
    assert state._game_over is False
    assert state._winner is None


def test_game_components_are_correctly_assigned():
    """Test that Game correctly assigns its components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_collision_detection_with_valid_inputs():
    """Test collision detection with valid inputs."""
    collision = Collision()
    
    # Test case where collision occurs
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.05, 0.05),
        tank_size=(1.0, 1.0),
        projectile_size=(0.1, 0.1)
    )
    assert result is True
    
    # Test case where no collision occurs
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(2.0, 2.0),
        tank_size=(1.0, 1.0),
        projectile_size=(0.1, 0.1)
    )
    assert result is False


def test_collision_detection_with_invalid_inputs():
    """Test collision detection with invalid inputs returns None."""
    collision = Collision()
    
    # Test with invalid tank position (string instead of number)
    result = collision.detect(
        tank_position=("invalid", 0.0),
        projectile_position=(0.0, 0.0),
        tank_size=(1.0, 1.0),
        projectile_size=(0.1, 0.1)
    )
    assert result is None
    
    # Test with invalid projectile position (string instead of number)
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=("invalid", 0.0),
        tank_size=(1.0, 1.0),
        projectile_size=(0.1, 0.1)
    )
    assert result is None


def test_state_update_with_collision():
    """Test state update when collision is detected."""
    state = State()
    
    # Initially health should be 100 and score should be 0
    initial_state = state.get_state()
    assert initial_state["health"] == 100
    assert initial_state["score"] == 0
    
    # Update state with collision detected
    state.update(collision_detected=True)
    
    # After collision, health should decrease by 10 and score increase by 10
    updated_state = state.get_state()
    assert updated_state["health"] == 90
    assert updated_state["score"] == 10


def test_state_update_game_over_conditions():
    """Test state update when game over conditions are met."""
    state = State()
    
    # Set health to 0 to trigger game over
    state._health = 0
    state.update()
    
    # Check that game is over and enemy is winner
    final_state = state.get_state()
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Enemy"
    
    # Reset state and set score to 100 to test player win
    state.reset()
    state._score = 100
    state.update()
    
    # Check that game is over and player is winner
    final_state = state.get_state()
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Player"