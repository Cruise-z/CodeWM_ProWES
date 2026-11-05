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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # This should not raise an exception
    tank.move()


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(position=(5.0, 5.0), direction=90.0)
    
    # This should return a position tuple or None
    result = tank.fire()
    assert result is None or isinstance(result, tuple)


def test_projectile_movement():
    """Test that the Projectile class can move without errors."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Store initial position
    initial_position = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Position should have changed
    assert projectile._position != initial_position


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    collision = Collision()
    
    # This should not raise an exception
    result = collision.detect(tank, projectile)
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State class can update without errors."""
    state = State()
    
    # This should not raise an exception
    state.update()
    
    # Verify that the state can be retrieved
    game_state = state.get_state()
    assert isinstance(game_state, dict)
    assert 'score' in game_state
    assert 'health' in game_state
    assert 'round_number' in game_state
    assert 'game_over' in game_state


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise an exception
    game.run()


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and running a cycle."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify they can be created and accessed
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    assert game is not None
    
    # Verify game components are properly wired
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state