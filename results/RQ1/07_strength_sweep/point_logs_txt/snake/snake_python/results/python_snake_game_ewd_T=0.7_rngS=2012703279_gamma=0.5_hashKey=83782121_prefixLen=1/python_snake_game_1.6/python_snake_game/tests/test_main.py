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
    # Initialize Pygame for testing
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game objects are properly created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert snake.direction == (1, 0)
    assert len(snake.get_all_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.get_head_position() == (120, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify initial position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] <= 780  # Within screen width minus segment size
    assert 0 <= pos[1] <= 580  # Within screen height minus segment size
    
    # Generate new food position
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Position should have changed
    assert old_pos != new_pos
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame for testing
    pygame.init()
    
    # Create game objects
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test no collision
    result = collision.check_collision(snake, food)
    assert result == "none"
    
    # Test food collision (manually set same position)
    snake.segments = [(0, 0)]
    food.position = (0, 0)
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Clean up
    pygame.quit()


def test_runtime_wiring():
    """Test that the main entry point can be imported and run without errors."""
    # This test verifies the basic import and structure
    # The actual runtime behavior is tested via the main function
    
    # Verify we can import everything without error
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify classes exist and are callable
    assert callable(Game)
    assert callable(Snake)
    assert callable(Food)
    assert callable(Collision)
    
    # Verify we can create instances
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they are the correct types
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)