"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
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


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_methods_exist():
    """Test that Tank has the required methods."""
    tank = Tank()
    
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    
    # Verify methods are callable
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_methods_exist():
    """Test that Projectile has the required methods."""
    projectile = Projectile()
    
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    
    # Verify methods are callable
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_methods_exist():
    """Test that Collision has the required methods."""
    collision = Collision()
    
    assert hasattr(collision, 'detect')
    
    # Verify method is callable
    assert callable(getattr(collision, 'detect'))


def test_state_methods_exist():
    """Test that State has the required methods."""
    state = State()
    
    assert hasattr(state, 'update')
    
    # Verify method is callable
    assert callable(getattr(state, 'update'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running game components."""
    # Test that we can call methods on each component
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # These calls should not raise exceptions
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect()
    state.update()
    
    # Test that firing sets the correct state
    assert tank._is_firing is True


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection returns boolean."""
    collision = Collision()
    
    # Test that detect method returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)
    
    # Test that the default implementation returns False
    assert result is False