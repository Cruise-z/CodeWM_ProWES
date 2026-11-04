"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule work correctly.
"""

import sys
from unittest.mock import Mock, patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """Test that the Game class can be initialized with default components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_with_custom_components() -> None:
    """Test that the Game class can be initialized with custom components."""
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    assert game._tank is mock_tank
    assert game._projectile is mock_projectile
    assert game._collision is mock_collision
    assert game._state is mock_state


def test_game_run_method_calls_expected_functions() -> None:
    """Test that the Game.run() method calls expected functions in correct order."""
    # Create mocks for all components
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    # Configure mocks to simulate normal operation
    mock_state.is_game_over.side_effect = [False, True]  # Run once, then end
    mock_tank.fire.return_value = (1.0, 1.0)
    
    # Create game with mocks
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    # Call run method
    game.run()
    
    # Verify expected calls
    mock_state.initialize.assert_called_once()
    mock_tank.move.assert_called_once()
    mock_tank.fire.assert_called_once()
    mock_projectile.move.assert_called_once()
    mock_projectile.interact.assert_called_once()
    mock_collision.detect.assert_called_once_with(
        mock_tank.get_position.return_value,
        mock_projectile.get_position.return_value
    )
    mock_state.update.assert_called_once_with(
        mock_tank.get_position.return_value,
        mock_projectile.get_position.return_value
    )


def test_collision_detection_basic() -> None:
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test case 1: Objects very close (should collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    assert collision.detect(tank_pos, proj_pos) is True
    
    # Test case 2: Objects far apart (should not collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    assert collision.detect(tank_pos, proj_pos) is False
    
    # Test case 3: Objects exactly at threshold (should collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (1.0, 0.0)
    assert collision.detect(tank_pos, proj_pos) is True


def test_tank_movement() -> None:
    """Test tank movement functionality."""
    tank = Tank(position=(0.0, 0.0))
    
    # Test default movement (no change)
    original_pos = tank.get_position()
    tank.move()
    assert tank.get_position() == original_pos
    
    # Test movement in x direction
    tank.move((1.0, 0.0))
    assert tank.get_position() == (1.0, 0.0)
    
    # Test movement in both directions
    tank.move((2.0, 3.0))
    assert tank.get_position() == (3.0, 3.0)


def test_projectile_movement_and_velocity() -> None:
    """Test projectile movement and velocity handling."""
    projectile = Projectile(
        position=(0.0, 0.0),
        velocity=(1.0, 1.0)
    )
    
    # Verify initial state
    assert projectile.get_position() == (0.0, 0.0)
    assert projectile.get_velocity() == (1.0, 1.0)
    
    # Move projectile
    projectile.move()
    assert projectile.get_position() == (1.0, 1.0)
    
    # Change velocity
    projectile.set_velocity((2.0, 2.0))
    assert projectile.get_velocity() == (2.0, 2.0)
    
    # Move again with new velocity
    projectile.move()
    assert projectile.get_position() == (3.0, 3.0)


def test_game_state_management() -> None:
    """Test game state management functionality."""
    state = State()
    
    # Verify initial state
    assert state.is_game_over() is False
    assert state.get_score() == 0
    assert state.get_tank_position() == (0.0, 0.0)
    assert state.get_projectile_position() == (0.0, 0.0)
    
    # Initialize state
    state.initialize()
    assert state.is_game_over() is False
    assert state.get_score() == 0
    assert state.get_tank_position() == (0.0, 0.0)
    assert state.get_projectile_position() == (0.0, 0.0)
    
    # Update state
    state.update((1.0, 1.0), (2.0, 2.0))
    assert state.get_tank_position() == (1.0, 1.0)
    assert state.get_projectile_position() == (2.0, 2.0)
    
    # Set score
    state.set_score(100)
    assert state.get_score() == 100


def test_main_function_runtime_wiring() -> None:
    """Test that the main function properly wires up and runs the game."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        mock_game_instance = Mock()
        mock_game_class.return_value = mock_game_instance
        
        # Import and run main function
        from Main import main
        
        # Mock sys.exit to prevent actual exit
        with patch.object(sys, 'exit') as mock_exit:
            result = main()
            
            # Verify the game was instantiated and run
            mock_game_class.assert_called_once()
            mock_game_instance.run.assert_called_once()
            assert result == 0
            mock_exit.assert_called_once_with(0)