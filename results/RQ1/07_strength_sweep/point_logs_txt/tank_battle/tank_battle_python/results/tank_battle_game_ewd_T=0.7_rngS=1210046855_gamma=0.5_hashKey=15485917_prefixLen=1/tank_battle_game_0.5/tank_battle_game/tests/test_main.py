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
    """Test that the Game class can be initialized successfully."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank.get_position() == (0.0, 0.0)
    assert tank.get_direction() == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.get_position() == (0.0, 0.0)
    assert projectile.get_velocity() == (0.0, 0.0)


def test_collision_initialization():
    """Test that the Collision class can be initialized successfully."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)
    assert collision.get_collision_radius() == 10.0


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    game_data = state.get_state()
    assert game_data["score"] == 0
    assert game_data["tank_health"] == 100
    assert game_data["projectiles_fired"] == 0
    assert game_data["game_over"] is False
    assert game_data["winner"] is None


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_collision_detection_without_collision():
    """Test collision detection when no collision occurs."""
    collision = Collision()
    tank = Tank((0.0, 0.0))
    projectile = Projectile((20.0, 20.0))
    
    # With default radius of 10.0, distance is sqrt(800) ≈ 28.28 > 10
    result = collision.detect(tank, [projectile])
    assert result is False


def test_collision_detection_with_collision():
    """Test collision detection when a collision occurs."""
    collision = Collision()
    tank = Tank((0.0, 0.0))
    projectile = Projectile((5.0, 5.0))  # Distance is sqrt(50) ≈ 7.07 < 10
    
    result = collision.detect(tank, [projectile])
    assert result is True


def test_projectile_movement():
    """Test that projectile movement updates position correctly."""
    projectile = Projectile((0.0, 0.0), (1.0, 1.0))
    initial_pos = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    new_pos = projectile.get_position()
    
    # Check that position has changed according to velocity
    assert new_pos == (1.0, 1.0)
    assert new_pos != initial_pos


def test_tank_movement():
    """Test that tank movement method exists and can be called."""
    tank = Tank()
    # This should not raise an exception
    tank.move()
    # Position should remain unchanged since move is stubbed
    assert tank.get_position() == (0.0, 0.0)


def test_tank_firing():
    """Test that tank firing method exists and can be called."""
    tank = Tank()
    # This should not raise an exception
    tank.fire()
    # Position should remain unchanged since fire is stubbed
    assert tank.get_position() == (0.0, 0.0)


def test_state_updates():
    """Test basic state update functionality."""
    state = State()
    
    # Test score manipulation
    state.set_score(100)
    assert state.get_score() == 100
    
    state.increment_score(50)
    assert state.get_score() == 150
    
    # Test health manipulation
    state.set_tank_health(80)
    assert state.get_tank_health() == 80
    
    state.decrement_tank_health(20)
    assert state.get_tank_health() == 60
    
    # Test projectile counter
    state.set_projectiles_fired(5)
    assert state.get_projectiles_fired() == 5
    
    state.increment_projectiles_fired()
    assert state.get_projectiles_fired() == 6
    
    # Test game over and winner
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    state.set_winner("Player1")
    assert state.get_winner() == "Player1"