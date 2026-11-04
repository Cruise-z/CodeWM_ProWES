"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch

# Import the core modules that should be available
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the core modules can be imported and instantiated correctly.
    
    This test verifies that the basic runtime wiring works as expected,
    ensuring that all core components can be imported and created without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Snake can be instantiated
    snake = Snake((100, 100))
    assert snake is not None
    
    # Test that Food can be instantiated
    food = Food((40, 30))
    assert food is not None
    
    # Test that Collision can be instantiated (it's a static class)
    collision = Collision()
    assert collision is not None


def test_core_rule_snake_movement():
    """
    Test the basic snake movement functionality.
    
    This test focuses on one small core rule: snake movement logic.
    It verifies that the snake moves correctly in different directions
    and maintains proper segment positioning.
    """
    # Create a snake at the origin
    snake = Snake((0, 0), 20)
    
    # Test initial state
    assert snake.head == (0, 0)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (20, 0)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (20, 20)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (0, 20)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (0, 0)


def test_core_rule_food_generation():
    """
    Test the basic food generation functionality.
    
    This test focuses on one small core rule: food generation logic.
    It verifies that food can be generated and positioned correctly.
    """
    # Create food in a 40x30 grid
    food = Food((40, 30), 20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Position should have changed
    assert food.position != old_position
    
    # Position should be within valid bounds
    grid_x, grid_y = food.position
    assert 0 <= grid_x < 40 * 20
    assert 0 <= grid_y < 30 * 20


def test_core_rule_collision_detection():
    """
    Test the basic collision detection functionality.
    
    This test focuses on one small core rule: collision detection logic.
    It verifies that collisions between snake and boundaries are detected correctly.
    """
    # Create a snake near the boundary
    snake = Snake((0, 0), 20)
    
    # Test boundary collision when snake is at top-left corner
    boundaries = (800, 600)
    collision_result = Collision.check_snake_boundary_collision(snake, boundaries)
    assert collision_result is True
    
    # Create a snake in the middle
    snake_middle = Snake((400, 300), 20)
    collision_result = Collision.check_snake_boundary_collision(snake_middle, boundaries)
    assert collision_result is False
    
    # Test self collision (snake with just one segment should not collide with itself)
    snake_single = Snake((100, 100), 20)
    collision_result = Collision.check_snake_self_collision(snake_single)
    assert collision_result is False


def test_game_initialization():
    """
    Test that the game initializes correctly.
    
    This test verifies that the Game class properly initializes its components
    and sets up the basic game state.
    """
    # Create a game instance
    game = Game(800, 600, 40, 30)
    
    # Verify game properties are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Verify game objects are initialized
    assert game.snake is not None
    assert game.food is not None
    
    # Verify snake is initialized at correct position
    assert game.snake.head == (400, 300)  # Center of screen


def test_headless_game_run():
    """
    Test that the game can be run in headless mode.
    
    This test simulates running the game without a display, verifying
    that the core game logic works without GUI dependencies.
    """
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.display.flip') as mock_flip:
        
        # Setup mocks
        mock_events.return_value = [
            pygame.event.Event(pygame.QUIT)
        ]
        mock_display.return_value = None
        mock_clock.return_value = None
        
        # Create a game instance
        game = Game(800, 600, 40, 30)
        
        # Mock the update and render methods to avoid actual drawing
        original_update = game._update
        original_render = game._render
        
        def mock_update():
            # Just call the original method but don't actually process anything
            pass
        
        def mock_render():
            # Just call the original method but don't actually draw anything
            pass
        
        game._update = mock_update
        game._render = mock_render
        
        # Try to run the game (this would normally block, but our mocks prevent it)
        try:
            # This should not raise an exception
            game.run_game()
        except SystemExit:
            # Expected when pygame.QUIT is processed
            pass
        
        # Verify that pygame was initialized and quit
        mock_init.assert_called_once()
        mock_quit.assert_called_once()
        
        # Verify that display was set up
        mock_display.assert_called_once_with((800, 600))
        
        # Verify that the clock was created
        mock_clock.assert_called_once()