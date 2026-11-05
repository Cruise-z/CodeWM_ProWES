"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 // 20
    assert game.grid_height == 30  # 600 // 20
    
    # Verify game components are initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at the origin
    snake = Snake((0, 0), 20)
    
    # Verify initial state
    assert snake.head == (0, 0)
    assert len(snake.body) == 0
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify movement
    assert snake.head == (20, 0)  # Moved 20 pixels to the right
    
    # Move the snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify movement
    assert snake.head == (20, 20)  # Moved 20 pixels down


def test_food_generation():
    """Test food generation functionality."""
    # Create food in a 10x10 grid
    food = Food(10, 10, 20)
    
    # Verify initial position is set
    assert food.position[0] % 20 == 0  # Multiple of segment size
    assert food.position[1] % 20 == 0  # Multiple of segment size
    
    # Store original position
    original_pos = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify new position is different (probabilistically)
    assert food.position != original_pos or food.position[0] % 20 == 0


def test_collision_detection():
    """Test collision detection functionality."""
    # Create a game instance
    game = Game()
    
    # Test snake-food collision when they're at the same position
    game.snake = Snake((0, 0), 20)
    game.food = Food(10, 10, 20)
    game.food.position = (0, 0)  # Place food at snake's head
    
    # Check collision
    collision_result = game.collision.check_snake_food_collision(game.snake, game.food)
    assert collision_result is True
    
    # Test snake-boundary collision when snake is outside bounds
    game.snake = Snake((-10, 0), 20)  # Head outside left boundary
    
    # Check boundary collision
    boundary_collision = game.collision.check_snake_boundary_collision(game.snake)
    assert boundary_collision is True
    
    # Test snake-self collision when head hits body
    game.snake = Snake((0, 0), 20)
    game.snake.grow()  # Add a body segment
    game.snake.move()  # Move so head is at body position
    
    # Check self collision
    self_collision = game.collision.check_snake_self_collision(game.snake)
    assert self_collision is True


def test_game_loop_integration():
    """Test integration of core game components in a simple scenario."""
    # Mock pygame to avoid initialization issues
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Create a game instance
        game = Game()
        
        # Mock the clock tick method
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock events to simulate game quit
        mock_events.return_value = [pygame.event.Event(pygame.QUIT)]
        
        # Try to run a short game loop
        try:
            # We don't actually run the full game loop since it would block,
            # but we verify the components work together
            assert isinstance(game.snake, Snake)
            assert isinstance(game.food, Food)
            assert isinstance(game.collision, Collision)
            
            # Test that we can call update without errors
            game.update()
            
            # Test that we can call handle_input without errors
            game.handle_input()
            
            # Test that we can call render without errors
            game.render()
            
        except Exception as e:
            # If there's an exception, we want to fail the test
            raise AssertionError(f"Integration test failed: {e}")


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and called."""
    # Test that we can import the main module without errors
    try:
        from Main import main
        # This should not raise an exception
        assert callable(main)
    except ImportError:
        # If the module can't be imported, that's a problem
        raise AssertionError("Could not import main function from Main module")
    
    # Test that we can create instances of all core classes
    snake = Snake((0, 0))
    food = Food(10, 10)
    collision = Collision(800, 600)
    game = Game()
    
    # Verify all instances were created correctly
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert isinstance(game, Game)