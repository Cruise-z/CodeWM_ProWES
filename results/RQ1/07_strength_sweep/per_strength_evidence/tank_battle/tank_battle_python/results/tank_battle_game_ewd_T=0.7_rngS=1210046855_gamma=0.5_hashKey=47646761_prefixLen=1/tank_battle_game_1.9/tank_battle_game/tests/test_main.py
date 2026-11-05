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
    tank = Tank(position=(100.0, 100.0), direction=0.0)
    
    # Test initial state
    assert tank.position == (100.0, 100.0)
    assert tank.direction == 0.0
    
    # Test moving forward
    tank.move(forward=True)
    # After moving forward at 0 degrees, should be at (105.0, 100.0)
    # (since speed is 5.0 units per tick)
    expected_x = 100.0 + 5.0  # cos(0) = 1
    expected_y = 100.0 + 0.0  # sin(0) = 0
    assert tank.position[0] == pytest.approx(expected_x)
    assert tank.position[1] == pytest.approx(expected_y)
    
    # Test turning left
    tank.move(turn_left=True)
    assert tank.direction == 350.0  # 0 - 10 = -10, normalized to 350
    
    # Test turning right
    tank.move(turn_right=True)
    assert tank.direction == 0.0  # 350 + 10 = 360, normalized to 0


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(100.0, 100.0), direction=0.0, speed=10.0)
    
    # Test initial state
    assert projectile.position == (100.0, 100.0)
    assert projectile.direction == 0.0
    assert projectile.active is True
    
    # Test movement
    projectile.move()
    # After moving at 0 degrees with speed 10.0, should be at (110.0, 100.0)
    expected_x = 100.0 + 10.0  # cos(0) = 1
    expected_y = 100.0 + 0.0   # sin(0) = 0
    assert projectile.position[0] == pytest.approx(expected_x)
    assert projectile.position[1] == pytest.approx(expected_y)


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (15.0, 0.0)  # Within collision distance of 25 (20+5)
    result = collision.detect(tank_pos, proj_pos, True)
    assert result is True
    
    # Test no collision when objects are far apart
    proj_pos_far = (30.0, 0.0)  # Outside collision distance
    result = collision.detect(tank_pos, proj_pos_far, True)
    assert result is False
    
    # Test no collision when projectile is inactive
    result = collision.detect(tank_pos, proj_pos, False)
    assert result is False


def test_game_loop_basic():
    """Test that the game loop runs without errors (basic wiring)."""
    game = Game()
    
    # We can't actually run the infinite loop, but we can verify
    # that the components are properly wired and accessible
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Verify that state update works (even though it's a placeholder)
    game._state.update()
    
    # Verify that we can call methods on the components
    game._tank.move()
    game._projectile.move()
    
    # Verify that collision detection works
    collision_result = game._collision.detect(
        game._tank.position, 
        game._projectile.position, 
        game._projectile.active
    )
    assert isinstance(collision_result, bool)


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Test initial state
    game_state = state.get_state()
    assert game_state["game_running"] is True
    assert game_state["scores"] == {"player": 0, "enemy": 0}
    assert game_state["round_number"] == 1
    
    # Test setting state
    new_state = {
        "game_running": False,
        "scores": {"player": 10, "enemy": 5},
        "round_number": 5
    }
    state.set_state(new_state)
    
    updated_state = state.get_state()
    assert updated_state["game_running"] is False
    assert updated_state["scores"] == {"player": 10, "enemy": 5}
    assert updated_state["round_number"] == 5
    
    # Test reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state["game_running"] is True
    assert reset_state["scores"] == {"player": 0, "enemy": 0}
    assert reset_state["round_number"] == 1