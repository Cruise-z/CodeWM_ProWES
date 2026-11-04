"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as required by the protocol specification.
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
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify position changed as expected
    assert tank.x == initial_x + 2.0 * 0.1
    assert tank.y == initial_y + 2.0 * 0.1


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank()
    
    # Fire the tank and verify return value
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Verify position changed as expected
    assert projectile.x == initial_x + 3.0 * 0.1
    assert projectile.y == initial_y + 3.0 * 0.1


def test_projectile_interaction():
    """Test basic projectile interaction functionality."""
    projectile = Projectile()
    
    # Interact with environment and verify return value
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test non-colliding objects
    result = collision.detect(
        obj1_pos=(0.0, 0.0),
        obj1_size=(1.0, 1.0),
        obj2_pos=(2.0, 2.0),
        obj2_size=(1.0, 1.0)
    )
    assert result is False
    
    # Test colliding objects
    result = collision.detect(
        obj1_pos=(0.0, 0.0),
        obj1_size=(2.0, 2.0),
        obj2_pos=(1.0, 1.0),
        obj2_size=(2.0, 2.0)
    )
    assert result is True


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    game_data = state.get_state()
    assert game_data['score'] == 0
    assert game_data['health'] == 100
    assert game_data['level'] == 1
    assert game_data['game_over'] is False
    assert game_data['winner'] is None
    
    # Test updating score
    state.set_score(50)
    assert state.get_score() == 50
    
    # Test adding score
    state.add_score(25)
    assert state.get_score() == 75
    
    # Test health management
    state.set_health(80)
    assert state.get_health() == 80
    
    # Test reducing health
    state.reduce_health(20)
    assert state.get_health() == 60
    
    # Test level management
    state.set_level(3)
    assert state.get_level() == 3
    
    # Test game over status
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test winner management
    state.set_winner("Player1")
    assert state.get_winner() == "Player1"


def test_game_run_method():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() should not raise an exception")


def test_runtime_wiring():
    """Test that all modules can be imported and work together as expected."""
    # Import all modules to ensure they can be imported
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify they work together
    game = Game()
    assert isinstance(game, Game)
    
    # Verify all components are accessible and functional
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify basic operations work
    game.tank.move()
    game.projectile.move()
    game.collision.detect((0, 0), (1, 1), (0.5, 0.5), (1, 1))
    game.state.update(score=10)
    
    assert True  # If we reach here, all wiring works correctly