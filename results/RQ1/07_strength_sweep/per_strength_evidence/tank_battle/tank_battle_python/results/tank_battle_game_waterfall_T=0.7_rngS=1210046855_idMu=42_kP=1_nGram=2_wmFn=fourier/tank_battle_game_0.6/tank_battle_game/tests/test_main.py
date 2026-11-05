"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core collision detection logic functions as expected.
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
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0


def test_tank_initialization_with_parameters():
    """Test that the Tank class can be initialized with custom values."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    assert tank.position == (10.0, 20.0)
    assert tank.direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile.position == (0.0, 0.0)
    assert projectile.direction == 0.0
    assert projectile.speed == 1.0


def test_projectile_initialization_with_parameters():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(position=(5.0, 15.0), direction=90.0, speed=2.0)
    assert projectile.position == (5.0, 15.0)
    assert projectile.direction == 90.0
    assert projectile.speed == 2.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_collisions')
    assert collision.collisions == []


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    collision = Collision()
    
    result = collision.detect(tank, projectile)
    assert result is True
    assert len(collision.collisions) == 1
    assert collision.collisions[0] == (tank, projectile)


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(2.0, 2.0))
    collision = Collision()
    
    result = collision.detect(tank, projectile)
    assert result is False
    assert len(collision.collisions) == 0


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert hasattr(state, '_game_state')
    expected_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False,
        'winner': None
    }
    assert state.get_state() == expected_state


def test_state_update():
    """Test that the State class update method doesn't raise exceptions."""
    state = State()
    # This should not raise any exceptions
    state.update()


def test_state_management_functions():
    """Test various state management functions."""
    state = State()
    
    # Test incrementing score
    state.increment_score(10)
    assert state.get_state()['score'] == 10
    
    # Test decrementing health
    state.decrement_health(20)
    assert state.get_state()['health'] == 80
    
    # Test setting winner
    state.set_winner("Player1")
    assert state.get_state()['winner'] == "Player1"
    assert state.get_state()['game_over'] is True
    
    # Test resetting state
    state.reset()
    expected_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False,
        'winner': None
    }
    assert state.get_state() == expected_state


def test_runtime_wiring():
    """Test that all modules can be imported and used together."""
    # This test ensures that all the modules work together as expected
    # in terms of imports and basic instantiation
    
    # Import all modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they are all properly instantiated
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify basic method calls don't raise exceptions
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect(tank, projectile)
    state.update()