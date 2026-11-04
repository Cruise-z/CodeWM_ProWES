"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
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
    initial_position = tank.position
    
    # Move the tank forward
    tank.move(5.0)
    assert tank.position[0] == 5.0
    assert tank.position[1] == 0.0
    
    # Move the tank backward
    tank.move(-2.0)
    assert tank.position[0] == 3.0
    assert tank.position[1] == 0.0
    
    # Test direction property
    assert tank.direction == 0.0
    tank.direction = 90.0
    assert tank.direction == 90.0


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    initial_position = projectile.position
    
    # Move the projectile
    projectile.move(2.0)
    assert projectile.position[0] == 2.0
    assert projectile.position[1] == 2.0
    
    # Test velocity property
    assert projectile.velocity == (1.0, 1.0)
    projectile.velocity = (2.0, 2.0)
    assert projectile.velocity == (2.0, 2.0)
    
    # Test active property
    assert projectile.active is True
    projectile.hit_target()
    assert projectile.active is False


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.0, 0.0))
    
    collision_detector = Collision()
    
    # Test collision when objects are at the same position
    result = collision_detector.detect(tank, projectile, threshold=1.0)
    assert result is not None
    assert result[0] is True
    assert result[1] == "tank_projectile_collision"
    
    # Test no collision when objects are far apart
    tank2 = Tank(position=(5.0, 5.0))
    result2 = collision_detector.detect(tank2, projectile, threshold=1.0)
    assert result2 is not None
    assert result2[0] is False
    assert result2[1] is None


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Test initial state
    assert state.score == 0
    assert state.game_over is False
    assert state.round_number == 1
    
    # Test score update from collision
    state.update((True, "tank_projectile_collision"))
    assert state.score == 10
    
    # Test game over condition
    # Set score high enough to trigger game over
    state._score = 100
    state.update(None)
    assert state.game_over is True
    
    # Test reset functionality
    state.reset()
    assert state.score == 0
    assert state.game_over is False
    assert state.round_number == 1


def test_runtime_wiring():
    """Test that all components can work together in the game loop."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Test that we can call methods on components
    # These calls should not raise exceptions
    game._tank.move(1.0)
    game._tank.fire()
    game._projectile.move(1.0)
    game._projectile.interact()
    collision_result = game._collision.detect(game._tank, game._projectile)
    game._state.update(collision_result)
    
    # Verify that components have expected properties after operations
    assert game._tank.position[0] == 1.0
    assert game._tank.position[1] == 0.0
    assert game._projectile.active is True
    assert game._state.score == 0  # No actual collision in this test