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
    """Test that the Game class can be initialized correctly."""
    # Initialize pygame before creating Game instance
    pygame.init()
    
    try:
        # Create a Game instance with default parameters
        game = Game()
        
        # Verify that game components are properly initialized
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_screen')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')
        assert hasattr(game, '_clock')
        
        # Verify that the snake, food, and collision components are of correct types
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify initial game state
        assert game._game_over is False
        assert game._score == 0
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test the collision detection functionality with a simple scenario."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple snake at position (100, 100)
        snake = Snake(initial_position=(100, 100), initial_length=1)
        
        # Create food at the same position as snake head
        food = Food(screen_width=800, screen_height=600, cell_size=20)
        # Manually set food position to match snake head for testing
        food._position = snake.head
        
        # Create collision detector
        collision = Collision()
        
        # Check if collision occurs
        collision_result = collision.check_collision(snake, food)
        
        # Verify that collision is detected when snake head is at food position
        assert collision_result is True
        
        # Move snake away from food
        snake.change_direction((1, 0))  # Move right
        snake.move()
        
        # Check collision again
        collision_result = collision.check_collision(snake, food)
        
        # Verify that no collision occurs when snake head is not at food position
        assert collision_result is False
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a snake at position (100, 100)
        snake = Snake(initial_position=(100, 100), initial_length=1)
        
        # Store initial head position
        initial_head = snake.head
        
        # Move snake up
        snake.change_direction((0, -1))
        snake.move()
        
        # Check that head moved up
        assert snake.head[1] == initial_head[1] - 20  # Cell size is 20
        
        # Move snake left
        snake.change_direction((-1, 0))
        snake.move()
        
        # Check that head moved left
        assert snake.head[0] == initial_head[0] - 20  # Cell size is 20
        
        # Move snake down
        snake.change_direction((0, 1))
        snake.move()
        
        # Check that head moved down
        assert snake.head[1] == initial_head[1]  # Back to original Y
        
        # Move snake right
        snake.change_direction((1, 0))
        snake.move()
        
        # Check that head moved right
        assert snake.head[0] == initial_head[0]  # Back to original X
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create food instance
        food = Food(screen_width=800, screen_height=600, cell_size=20)
        
        # Store initial position
        initial_position = food.position
        
        # Generate new food
        food.generate_food()
        
        # Check that position changed
        assert food.position != initial_position
        
        # Check that food position is within bounds and aligned to grid
        assert 0 <= food.position[0] < 800
        assert 0 <= food.position[1] < 600
        assert food.position[0] % 20 == 0
        assert food.position[1] % 20 == 0
        
    finally:
        pygame.quit()


def test_self_collision():
    """Test that self collision detection works correctly."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a snake that will collide with itself
        snake = Snake(initial_position=(100, 100), initial_length=3)
        
        # Move the snake so that head touches middle segment
        snake.change_direction((1, 0))  # Move right
        snake.move()
        snake.change_direction((0, 1))  # Move down
        snake.move()
        
        # Check that self collision occurs
        collision = Collision()
        self_collision = collision.check_self_collision(snake)
        
        # Verify self collision is detected
        assert self_collision is True
        
    finally:
        pygame.quit()