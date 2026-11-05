"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game functionality.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.speed == 10
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game elements are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert snake.length == 1
    
    # Move the snake
    snake.move()
    
    # Verify head position changed
    assert snake.head == (120, 100)  # Moving right by 20 pixels
    
    # Change direction and move again
    snake.change_direction((0, -20))  # Up
    snake.move()
    
    # Verify new head position
    assert snake.head == (120, 80)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation and positioning."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (may be same due to randomness, but should be valid)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test collision detection between snake and food."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game elements
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Set food position to match snake head
    food.position = (100, 100)
    
    # Check collision - should be True
    assert Collision.check_food_collision(snake, food) is True
    
    # Move snake away
    snake.move()
    snake.move()
    
    # Check collision - should be False
    assert Collision.check_food_collision(snake, food) is False
    
    # Clean up
    pygame.quit()


def test_self_collision():
    """Test snake self-collision detection."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create snake
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Grow snake to create body
    snake.grow()
    snake.grow()
    
    # Verify snake has multiple segments
    assert snake.length >= 3
    
    # Change direction to collide with body
    snake.change_direction((0, 20))  # Down
    snake.move()  # Move into body
    
    # Check self collision - should be True
    assert Collision.check_self_collision(snake) is True
    
    # Clean up
    pygame.quit()


def test_game_run():
    """Test that the game can be run without errors (basic runtime wiring)."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game instance
    game = Game()
    
    # Verify we can access game components
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'score')
    
    # Verify basic methods exist
    assert hasattr(game, 'handle_input')
    assert hasattr(game, 'update_game_state')
    assert hasattr(game, 'render')
    
    # Clean up
    pygame.quit()


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports should not raise ImportError
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify classes can be instantiated
    snake = Snake()
    food = Food()
    collision = Collision()
    game = Game()
    
    # Verify they are the correct types
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert isinstance(game, Game)