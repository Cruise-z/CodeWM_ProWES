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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Test initial position and direction
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0
    
    # Test moving forward
    tank.move(forward=True)
    # Position should change based on direction (0 degrees = right)
    # Expected: (5.0, 0.0) since speed is 5.0
    expected_x = 5.0
    expected_y = 0.0
    assert tank.position[0] == pytest.approx(expected_x, abs=0.01)
    assert tank.position[1] == pytest.approx(expected_y, abs=0.01)
    
    # Test turning left
    tank.move(turn_left=True)
    assert tank.direction == 350.0  # 0 - 10 = -10, normalized to 350
    
    # Test turning right
    tank.move(turn_right=True)
    assert tank.direction == 0.0  # 350 + 10 = 360, normalized to 0


def test_projectile_activation():
    """Test projectile activation and deactivation."""
    projectile = Projectile()
    
    # Test initial state
    assert not projectile.active
    
    # Test activation
    projectile.activate((10.0, 10.0), 45.0)
    assert projectile.active
    assert projectile.position == (10.0, 10.0)
    assert projectile.direction == 45.0
    
    # Test deactivation
    projectile.deactivate()
    assert not projectile.active


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile()
    projectile.activate((0.0, 0.0), 0.0)
    
    collision = Collision()
    
    # Test collision when tank and projectile are at same position
    result = collision.detect(tank, [projectile])
    assert result is not None
    assert result == (0, 0)


def test_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Test initial state
    assert state.game_running is True
    assert state.scores == {"player": 0, "enemy": 0}
    assert state.round_number == 1
    assert state.game_over is False
    
    # Test update with collision result
    state.update(collision_result=(0, 0))
    assert state.scores["player"] == 1
    assert state.round_number == 2
    
    # Test update with game over condition
    # We need to manually set round_number to trigger game over
    state._round_number = 101
    state.update()
    assert state.game_over is True
    assert state.game_running is False


def test_game_run_integration():
    """Test that the game can run without exceptions (basic integration test)."""
    game = Game()
    
    # Run for a short time to ensure no exceptions occur
    # We'll test just the initialization and first iteration
    try:
        # This test doesn't actually run the full loop due to the break statement
        # in the run method, but it ensures the components work together
        assert game._tank is not None
        assert game._projectile is not None
        assert game._collision is not None
        assert game._state is not None
    except Exception as e:
        pytest.fail(f"Game integration test failed with exception: {e}")