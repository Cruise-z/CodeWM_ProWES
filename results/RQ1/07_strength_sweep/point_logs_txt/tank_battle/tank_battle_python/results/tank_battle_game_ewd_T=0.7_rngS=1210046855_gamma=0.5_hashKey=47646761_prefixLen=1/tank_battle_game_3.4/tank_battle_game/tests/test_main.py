"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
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
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank.get_position() == (0.0, 0.0)
    assert tank.get_health() == 100


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.get_position() == (0.0, 0.0)
    assert projectile.is_active() is True


def test_collision_initialization():
    """Test that the Collision class can be initialized with default values."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)
    assert collision._collision_threshold == 1.0


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    assert state.get_max_rounds() == 1000
    assert state.get_current_round() == 0
    assert state.is_game_over() is False


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank(0.0, 0.0)
    initial_pos = tank.get_position()
    
    tank.move(1.0, 1.0)
    new_pos = tank.get_position()
    
    assert new_pos == (1.0, 1.0)
    assert initial_pos != new_pos


def test_projectile_movement():
    """Test that the Projectile can move correctly."""
    projectile = Projectile(0.0, 0.0)
    initial_pos = projectile.get_position()
    
    projectile.move(1.0, 1.0)
    new_pos = projectile.get_position()
    
    assert new_pos == (5.0, 5.0)  # Default speed is 5.0
    assert initial_pos != new_pos


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank(10.0, 10.0)
    
    # Fire first time - should succeed
    projectile1 = tank.fire(0.0)
    assert projectile1 is not None
    assert isinstance(projectile1, Projectile)
    assert projectile1.get_position() == (10.0, 10.0)
    
    # Fire again too quickly - should fail due to cooldown
    projectile2 = tank.fire(0.5)  # Not enough time passed
    assert projectile2 is None


def test_collision_detection():
    """Test that Collision detection works correctly."""
    collision = Collision(2.0)
    tank = Tank(0.0, 0.0)
    projectile = Projectile(1.0, 1.0)
    
    # Should collide since distance is sqrt(2) which is less than threshold of 2.0
    assert collision.detect(projectile, tank) is True
    
    # Move projectile further away
    projectile.move(10.0, 10.0)
    
    # Should not collide now
    assert collision.detect(projectile, tank) is False


def test_game_state_update():
    """Test that the State can be updated correctly."""
    state = State(5)
    state.initialize()
    
    # Update several times
    for i in range(4):
        state.update()
        assert state.get_current_round() == i + 1
        assert state.is_game_over() is False
    
    # Update one more time to reach max rounds
    state.update()
    assert state.get_current_round() == 5
    assert state.is_game_over() is True


def test_game_integration():
    """Test basic integration between game components."""
    game = Game()
    
    # Verify components are properly set up
    assert game._tank is not None
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert game._collision is not None
    assert isinstance(game._collision, Collision)
    assert game._state is not None
    assert isinstance(game._state, State)
    
    # Verify initial state
    game._state.initialize()
    assert game._state.is_game_over() is False
    assert game._state.get_current_round() == 0