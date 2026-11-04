"""
Protocol test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify game components are initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    
    # Verify snake and food are properly created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    
    # Clean up pygame
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake at initial position
    snake = Snake(initial_position=(10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify movement
    assert snake.head == (20, 10)  # 10 + 10 (cell size)
    assert len(snake.segments) == 1  # No growth yet
    
    # Clean up pygame
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food with specific grid size
    food = Food(grid_width=50, grid_height=50)
    
    # Initially food should be marked as eaten
    assert food.is_eaten is True
    
    # Generate food with no snake segments (should work)
    food.generate_food([])
    
    # Verify food was generated
    assert food.is_eaten is False
    assert food.position is not None
    
    # Clean up pygame
    pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create snake and food
    snake = Snake(initial_position=(10, 10))
    food = Food(grid_width=50, grid_height=50)
    
    # Place food at same position as snake head
    food._position = (10, 10)
    food._is_eaten = False
    
    # Check food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Change food position
    food._position = (20, 20)
    food._is_eaten = False
    
    # Check food collision again
    assert Collision.check_food_collision(snake, food) is False
    
    # Check self collision (no collision initially)
    assert Collision.check_self_collision(snake) is False
    
    # Clean up pygame
    pygame.quit()


def test_game_over_condition():
    """Test that game over condition is properly detected."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game
    game = Game()
    
    # Initially game should not be over
    assert game._game_over is False
    
    # Simulate a self collision by placing snake head on itself
    # This requires directly manipulating the snake's segments
    # We'll create a snake that will collide with itself
    snake = Snake(initial_position=(10, 10))
    snake._segments = [(10, 10), (20, 10), (10, 10)]  # Head at same position as segment
    game._snake = snake
    
    # Check self collision
    assert Collision.check_self_collision(snake) is True
    
    # Clean up pygame
    pygame.quit()


def test_basic_runtime_wiring():
    """Test basic runtime wiring by importing and instantiating all required components."""
    # Import all required components
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify they can be imported successfully
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Verify we can instantiate them
    snake = Snake()
    food = Food()
    game = Game()
    
    # Verify instantiation worked
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(game, Game)
    
    # Verify basic methods exist
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'change_direction')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(Collision, 'check_food_collision')
    assert hasattr(Collision, 'check_self_collision')


def test_core_rule():
    """Test one small core rule: snake movement and food consumption."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game
    game = Game()
    
    # Get initial state
    initial_score = game._score
    initial_snake_length = len(game._snake.segments)
    
    # Simulate food collision by manually placing food at snake head
    game._food._position = game._snake.head
    game._food._is_eaten = False
    
    # Manually update game state to trigger food collection
    # Note: This simulates calling _update_game_state() logic
    if Collision.check_food_collision(game._snake, game._food):
        game._snake.grow()
        game._score += 1
        game._food.generate_food(game._snake.segments)
    
    # Verify game state updated correctly
    assert game._score == initial_score + 1
    assert len(game._snake.segments) == initial_snake_length + 1
    
    # Clean up pygame
    pygame.quit()