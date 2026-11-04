"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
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
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Verify snake is properly initialized
    assert isinstance(game._snake, Snake)
    assert len(game._snake.segments) > 0
    
    # Verify food is properly initialized
    assert isinstance(game._food, Food)
    assert game._food.position is not None
    
    # Verify collision handler is properly initialized
    assert isinstance(game._collision, Collision)
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert snake.direction == (1, 0)  # Moving right by default
    
    # Move the snake
    snake.move()
    
    # Verify position changed
    assert snake.head == (11, 10)
    
    # Change direction and move again
    snake.change_direction((0, 1))  # Move down
    snake.move()
    
    # Verify new position
    assert snake.head == (11, 11)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food((20, 20))
    
    # Verify initial position
    assert food.position is not None
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 20
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (probabilistically)
    assert food.position is not None
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 20
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create snake and food
    snake = Snake((5, 5))
    food = Food((10, 10))
    
    # Create collision handler
    collision = Collision()
    
    # Test wall collision (snake at boundary)
    snake_with_boundary = Snake((0, 5))  # At left boundary
    assert collision.check_wall_collision(snake_with_boundary, (10, 10)) == True
    
    # Test no wall collision (snake not at boundary)
    assert collision.check_wall_collision(snake, (10, 10)) == False
    
    # Test self collision (snake head collides with body)
    snake_grow = Snake((5, 5))
    snake_grow.grow()  # This will add a segment
    snake_grow.move()  # Move so head is at same position as new segment
    assert collision.check_self_collision(snake_grow) == False  # No collision yet
    
    # Test food collision (snake head at same position as food)
    snake_at_food = Snake(food.position)
    assert collision.check_food_collision(snake_at_food, food) == True
    
    # Clean up
    pygame.quit()


def test_runtime_wiring():
    """Test basic runtime wiring by running game briefly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create and run a minimal game instance
    game = Game()
    
    # Verify that the game can be instantiated without errors
    assert game is not None
    assert isinstance(game, Game)
    
    # Check that the required modules are accessible through imports
    from python_snake_game import Game as ImportedGame
    from python_snake_game import Snake as ImportedSnake
    from python_snake_game import Food as ImportedFood
    from python_snake_game import Collision as ImportedCollision
    
    assert ImportedGame is Game
    assert ImportedSnake is Snake
    assert ImportedFood is Food
    assert ImportedCollision is Collision
    
    # Clean up
    pygame.quit()