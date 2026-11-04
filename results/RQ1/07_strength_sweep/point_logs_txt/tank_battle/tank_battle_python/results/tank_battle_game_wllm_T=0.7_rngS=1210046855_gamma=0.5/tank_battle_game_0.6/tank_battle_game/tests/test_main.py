"""
Protocol test for the tank battle game.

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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify initial state
    assert tank.position == (10.0, 10.0)
    assert tank.direction == 45.0
    
    # Test movement (this should not raise an exception)
    tank.move()


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Test firing (this should not raise an exception)
    tank.fire()


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify initial state
    assert projectile.position == (5.0, 5.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Test movement (this should not raise an exception)
    projectile.move()


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Test interaction (this should not raise an exception)
    projectile.interact()


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision detection (this should not raise an exception)
    result = collision.detect()
    
    # In the current implementation, it should return False
    assert result is False


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Verify initial state
    assert state.score == 0
    assert state.round == 1
    assert state.game_over is False
    assert state.winner is None
    
    # Update state
    state.update()
    
    # Verify updated state
    assert state.score == 10
    assert state.round == 2
    assert state.game_over is False
    assert state.winner is None
    
    # Update again to trigger game over condition
    for _ in range(9):  # Update 9 more times to reach round 10
        state.update()
    
    # Verify final state after game over
    assert state.score == 100  # 10 points per update * 10 updates
    assert state.round == 11
    assert state.game_over is True
    assert state.winner == "Player"


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()