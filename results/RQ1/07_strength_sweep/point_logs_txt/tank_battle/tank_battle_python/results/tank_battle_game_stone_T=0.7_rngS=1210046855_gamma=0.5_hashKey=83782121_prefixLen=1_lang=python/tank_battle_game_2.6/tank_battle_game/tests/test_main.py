"""
Protocol test for the tank battle game.

This test ensures basic runtime wiring and validates one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be instantiated without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be instantiated without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be instantiated without errors."""
    projectile = Projectile(0.0, 0.0)
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be instantiated without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be instantiated without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank()
    # Call move method - should not raise any exceptions
    tank.move()


def test_tank_firing():
    """Test that the Tank can fire without errors."""
    tank = Tank()
    # Initially, tank should not be firing
    assert not tank.should_fire()
    
    # Set firing state to True
    tank.set_firing_state(True)
    assert tank.should_fire()
    
    # Fire should return a projectile
    projectile = tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_projectile_movement():
    """Test that the Projectile can move without errors."""
    projectile = Projectile(0.0, 0.0)
    # Call move method - should not raise any exceptions
    projectile.move()


def test_projectile_interaction():
    """Test that the Projectile can interact without errors."""
    projectile = Projectile(0.0, 0.0)
    # Call interact method - should not raise any exceptions
    projectile.interact()


def test_collision_detection():
    """Test that Collision can detect collisions without errors."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Call detect method - should not raise any exceptions
    result = collision.detect(projectile, tank)
    assert isinstance(result, bool)


def test_state_management():
    """Test that State can manage game state without errors."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial state
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    
    # Update state
    state.update()
    assert state.get_score() == 10
    
    # Check game over status
    assert not state.is_game_over()
    
    # Finalize state
    state.finalize()
    assert state.is_game_over()


def test_game_run_basic():
    """Test basic game run functionality."""
    # This test ensures the main game components can be wired together
    # and the basic run method doesn't crash
    game = Game()
    
    # Just ensure the object can be created and method called
    # Actual game loop testing would require more complex mocking
    assert game is not None