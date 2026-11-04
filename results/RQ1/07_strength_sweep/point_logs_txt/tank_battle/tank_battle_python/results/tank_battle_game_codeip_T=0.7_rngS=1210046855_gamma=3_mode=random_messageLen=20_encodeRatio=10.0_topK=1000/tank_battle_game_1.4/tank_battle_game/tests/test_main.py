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
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_collision_detection_with_valid_input():
    """Test collision detection with valid input parameters."""
    collision = Collision()
    
    # Test case where collision occurs
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test case where no collision occurs
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_collision_detection_with_invalid_input():
    """Test collision detection with invalid input parameters."""
    collision = Collision()
    
    # Test with invalid tank position (not a tuple)
    result = collision.detect("invalid", (0.0, 0.0))
    assert result is None
    
    # Test with invalid projectile position (not a tuple)
    result = collision.detect((0.0, 0.0), "invalid")
    assert result is None


def test_state_update_with_collision():
    """Test game state update when collision is detected."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state["lives"] == 3
    assert initial_state["score"] == 0
    
    # Update state with collision detected
    updated_state = state.update(collision_detected=True)
    
    # Verify lives decreased and game over condition
    assert updated_state["lives"] == 2
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Trigger game over condition
    state.update(collision_detected=True)
    state.update(collision_detected=True)
    final_state = state.update(collision_detected=True)
    
    assert final_state["lives"] == 0
    assert final_state["game_over"] is True
    assert final_state["winner"] == "enemy"


def test_state_update_with_projectile_destruction():
    """Test game state update when projectile is destroyed."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    
    # Update state with projectile destroyed
    updated_state = state.update(projectile_destroyed=True)
    
    # Verify score increased
    assert updated_state["score"] == 10


def test_game_run_method_exists():
    """Test that the Game.run() method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, the method executed without error
    except Exception:
        pytest.fail("Game.run() method raised an exception")


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and calling methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are created correctly
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that the game has the correct components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)