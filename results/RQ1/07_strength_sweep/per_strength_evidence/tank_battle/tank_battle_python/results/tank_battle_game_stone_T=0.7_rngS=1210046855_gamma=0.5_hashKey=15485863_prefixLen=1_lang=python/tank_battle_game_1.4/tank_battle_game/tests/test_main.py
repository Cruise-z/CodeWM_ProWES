"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Check that position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Fire the tank
    result = tank.fire()
    
    # Check that firing returns expected value
    assert result is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=2.0)
    
    # Check that position has changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Interact with environment
    result = projectile.interact()
    
    # Check that interaction returns expected value
    assert result is True


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision detection with overlapping objects
    tank_pos = (0.0, 0.0)
    proj_pos = (0.0, 0.0)
    
    result = collision.detect(tank_pos, proj_pos)
    
    # Should detect collision since they're at the same position
    assert result is True


def test_game_state_update():
    """Test that the State class can update game state."""
    state = State(score=10, round_number=2, game_over=False)
    
    # Update state with hit_target action
    state.update(action="hit_target")
    
    # Check that score increased
    assert state.score == 20
    
    # Update state with new_round action
    state.update(action="new_round")
    
    # Check that round number increased
    assert state.round_number == 3
    
    # Update state with game_over action
    state.update(action="game_over")
    
    # Check that game is over
    assert state.game_over is True


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a game instance."""
    # Create game instance
    game = Game()
    
    # Verify all components are properly linked
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that we can call methods without errors
    # Note: Actual execution would require more complex setup
    # but we're just testing that the structure works
    assert callable(game.tank.move)
    assert callable(game.tank.fire)
    assert callable(game.projectile.move)
    assert callable(game.projectile.interact)
    assert callable(game.collision.detect)
    assert callable(game.state.update)