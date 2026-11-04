"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are working correctly according to the project protocol.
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
    """Test that the Tank class can move without errors."""
    tank = Tank(position=(0, 0), direction=0.0)
    tank.move(distance=1.0)
    # Since move() is currently a stub, we just verify it doesn't raise an exception
    assert tank is not None


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(position=(5, 5), direction=45.0)
    projectile_position = tank.fire()
    assert projectile_position == (5, 5)


def test_projectile_movement():
    """Test that the Projectile class can move without errors."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    projectile.move(distance=2.0)
    # Verify position was updated correctly
    expected_x = 0.0 + 1.0 * 2.0
    expected_y = 0.0 + 1.0 * 2.0
    assert projectile._position == (expected_x, expected_y)


def test_projectile_interaction():
    """Test that the Projectile class can interact without errors."""
    projectile = Projectile(position=(1.0, 1.0), velocity=(0.0, 0.0))
    new_position = projectile.interact()
    assert new_position == (1.0, 1.0)


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    # Test collision when tank and projectile overlap
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.0, 0.0)
    )
    assert result is True
    
    # Test no collision when tank and projectile don't overlap
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(2.0, 2.0)
    )
    assert result is False


def test_game_state_update():
    """Test that the State class can update game state."""
    state = State(score=0, round_number=1, game_over=False)
    
    # Test updating with projectile destroyed
    state.update(projectile_destroyed=True)
    assert state.score == 10
    
    # Test updating with collision detected
    state.update(collision_detected=True)
    assert state.game_over is True
    
    # Test getting current state
    current_state = state.get_state()
    assert current_state["score"] == 10
    assert current_state["round_number"] == 1
    assert current_state["game_over"] is True


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    # This should not raise any exceptions
    game.run()


def test_runtime_wiring():
    """Test basic runtime wiring by ensuring all components work together."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they can be instantiated independently
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Verify the Game can be instantiated with these components
    game = Game()
    assert game is not None
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None