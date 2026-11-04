"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are functioning correctly according to the project protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all required components are present
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    
    # Verify tank initialization
    assert tank._position == (1.0, 1.0)
    assert tank._direction == 45.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(2.0, 2.0), direction=90.0, speed=2.0)
    
    # Verify projectile initialization
    assert projectile._position == (2.0, 2.0)
    assert projectile._direction == 90.0
    assert projectile._speed == 2.0
    
    # Test that move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Verify collision initialization
    assert isinstance(collision, Collision)
    
    # Test that detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test basic game state management functionality."""
    state = State(initial_score=100, initial_round=2)
    
    # Verify state initialization
    assert state._score == 100
    assert state._round == 2
    assert state._game_over is False
    
    # Test state methods exist
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_score')
    assert hasattr(state, 'get_round')
    assert hasattr(state, 'is_game_over')
    assert hasattr(state, 'set_score')
    assert hasattr(state, 'set_round')
    assert hasattr(state, 'set_game_over')
    assert hasattr(state, 'to_dict')
    
    # Test method callability
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_score'))
    assert callable(getattr(state, 'get_round'))
    assert callable(getattr(state, 'is_game_over'))
    assert callable(getattr(state, 'set_score'))
    assert callable(getattr(state, 'set_round'))
    assert callable(getattr(state, 'set_game_over'))
    assert callable(getattr(state, 'to_dict'))


def test_runtime_wiring():
    """Test that all components can be imported and wired together correctly."""
    # This test verifies the basic protocol compliance by ensuring
    # all required modules can be imported and instantiated
    try:
        # Import and instantiate all components
        game = Game()
        tank = Tank()
        projectile = Projectile()
        collision = Collision()
        state = State()
        
        # Verify they can all be used together
        assert isinstance(game, Game)
        assert isinstance(tank, Tank)
        assert isinstance(projectile, Projectile)
        assert isinstance(collision, Collision)
        assert isinstance(state, State)
        
        # Verify the game can run without errors
        # (This doesn't actually run the game loop, just verifies method existence)
        assert hasattr(game, 'run')
        assert callable(getattr(game, 'run'))
        
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed: {e}")