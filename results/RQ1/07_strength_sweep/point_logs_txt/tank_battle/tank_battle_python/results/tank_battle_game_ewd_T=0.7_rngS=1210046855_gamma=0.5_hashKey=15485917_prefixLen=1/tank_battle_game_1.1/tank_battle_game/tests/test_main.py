"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_tank_initialization_with_parameters():
    """Test that the Tank class can be initialized with custom values."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0


def test_projectile_initialization_with_parameters():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(position=(5.0, 15.0), direction=90.0, speed=10.0)
    assert projectile._position == (5.0, 15.0)
    assert projectile._direction == 90.0
    assert projectile._speed == 10.0


def test_collision_detection():
    """Test the collision detection functionality."""
    collision = Collision()
    assert collision is not None
    
    # Create two tanks at different positions
    tank1 = Tank(position=(0.0, 0.0))
    tank2 = Tank(position=(2.0, 2.0))
    
    # Create a projectile at the same position as tank1
    projectile1 = Projectile(position=(0.0, 0.0))
    
    # Test tank-projectile collision (should be True)
    result = collision.detect_tank_projectile_collision(tank1, projectile1)
    assert result is True
    
    # Test tank-projectile collision with no overlap (should be False)
    result = collision.detect_tank_projectile_collision(tank1, projectile1)
    assert result is True  # Since they're at the same position
    
    # Create a projectile far away from tank1
    projectile2 = Projectile(position=(5.0, 5.0))
    result = collision.detect_tank_projectile_collision(tank1, projectile2)
    assert result is False


def test_state_management():
    """Test the game state management functionality."""
    state = State()
    assert state is not None
    
    # Check initial state
    initial_state = state.get_state()
    expected_initial = {
        "score": 0,
        "health": 100,
        "game_over": False,
        "winner": None
    }
    assert initial_state == expected_initial
    
    # Test state reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state == expected_initial


def test_runtime_wiring():
    """Test that all modules can be imported and connected properly."""
    # This test ensures that all modules can be imported and used together
    # as specified in the protocol
    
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
    
    # Verify all objects were created successfully
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Test that the game components can work together
    # (This is a minimal integration test)
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Test basic functionality exists
    assert callable(tank.move)
    assert callable(tank.fire)
    assert callable(projectile.move)
    assert callable(projectile.interact)
    assert callable(collision.detect_tank_projectile_collision)
    assert callable(collision.detect_projectile_wall_collision)
    assert callable(state.update)
    assert callable(state.get_state)
    assert callable(state.reset)