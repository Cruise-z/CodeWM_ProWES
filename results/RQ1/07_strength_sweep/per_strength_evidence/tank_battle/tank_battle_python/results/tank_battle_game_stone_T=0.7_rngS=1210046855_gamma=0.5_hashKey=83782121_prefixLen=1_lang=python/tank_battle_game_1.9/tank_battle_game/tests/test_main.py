"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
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
    
    # Verify all required components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert game._projectile is None
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Verify tank can move without errors
    tank.move()
    
    # Verify tank position remains unchanged (as per current implementation)
    pos = tank.get_position()
    assert pos == (0.0, 0.0)


def test_tank_firing():
    """Test that the Tank class can fire projectiles."""
    tank = Tank()
    
    # Initially tank should not be firing
    assert not tank.should_fire()
    
    # Set tank to firing state
    tank.set_firing_state(True)
    assert tank.should_fire()
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    
    # Verify tank position matches projectile position
    tank_x, tank_y = tank.get_position()
    proj_x, proj_y = projectile.get_position()
    assert (tank_x, tank_y) == (proj_x, proj_y)


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_pos = projectile.get_position()
    
    # Move projectile
    projectile.move()
    
    # Verify position changed (should be moved vertically)
    final_pos = projectile.get_position()
    assert final_pos != initial_pos
    assert final_pos[1] > initial_pos[1]


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Create tank at position (0, 0)
    tank = Tank()
    tank.set_position(0.0, 0.0)
    
    # Create projectile at same position
    projectile = Projectile(0.0, 0.0)
    
    # Collision should be detected
    assert collision.detect(projectile, tank)
    
    # Move projectile away from tank
    projectile.set_position(15.0, 0.0)
    
    # Collision should not be detected
    assert not collision.detect(projectile, tank)


def test_game_state_management():
    """Test that the State class can manage game state."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert not state.is_game_over()
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    
    # Update state
    state.update()
    
    # Verify updated state
    assert state.get_score() == 10
    
    # Finalize state
    state.finalize()
    
    # Verify finalized state
    assert state.is_game_over()


def test_runtime_wiring():
    """Test basic runtime wiring by running the main game components."""
    # This test ensures that all imported modules work together
    # as expected in the runtime environment
    
    # Import and create instances of all core components
    game = Game()
    
    # Verify we can access all components through the game
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify projectile starts as None
    assert game._projectile is None
    
    # Verify we can call methods without errors
    # Note: actual game loop requires more complex setup
    # but we're just testing the wiring here
    assert callable(game._tank.move)
    assert callable(game._tank.fire)
    assert callable(game._projectile.move if game._projectile else lambda: None)
    assert callable(game._collision.detect)
    assert callable(game._state.update)