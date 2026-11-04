"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together correctly.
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
    """Test that the Tank can move correctly."""
    tank = Tank(x=10.0, y=20.0)
    assert tank.x == 10.0
    assert tank.y == 20.0
    
    tank.move(dx=5.0, dy=3.0)
    assert tank.x == 15.0
    assert tank.y == 23.0


def test_tank_firing():
    """Test that the Tank can fire correctly."""
    tank = Tank()
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test that the Projectile can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, velocity_x=2.0, velocity_y=3.0)
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.velocity_x == 2.0
    assert projectile.velocity_y == 3.0
    
    projectile.move()
    assert projectile.x == 2.0
    assert projectile.y == 3.0


def test_projectile_interaction():
    """Test that the Projectile can interact correctly."""
    projectile = Projectile()
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test that the Collision system can detect collisions."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0)
    
    collision = Collision()
    result = collision.detect(tank, projectile)
    assert result is True  # Distance is sqrt(50) which is less than 10


def test_collision_boundary_detection():
    """Test that the Collision system can detect boundary hits."""
    projectile = Projectile(x=-1.0, y=0.0)
    collision = Collision()
    result = collision.detect_projectile_boundary(projectile, 100.0, 100.0)
    assert result is True


def test_game_state_management():
    """Test that the State system can manage game state correctly."""
    state = State()
    
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_round_number() == 1
    
    state.increment_score(10)
    assert state.get_score() == 10
    
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    state.next_round()
    assert state.get_round_number() == 2
    
    state.reset()
    assert state.get_score() == 0
    assert state.is_game_over() is False
    assert state.get_round_number() == 1


def test_game_run_method():
    """Test that the Game's run method executes without errors."""
    game = Game()
    # This test mainly ensures that the method doesn't raise exceptions
    # The actual behavior is tested through component-specific tests
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")