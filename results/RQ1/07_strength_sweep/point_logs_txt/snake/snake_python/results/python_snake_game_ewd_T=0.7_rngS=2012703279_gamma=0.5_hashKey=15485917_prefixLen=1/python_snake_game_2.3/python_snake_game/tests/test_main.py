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
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a Game instance with default parameters
        game = Game()
        
        # Verify that the game components are properly initialized
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_screen_width')
        assert hasattr(game, '_screen_height')
        assert hasattr(game, '_cell_size')
        
        # Verify snake initialization
        assert isinstance(game._snake, Snake)
        
        # Verify food initialization
        assert isinstance(game._food, Food)
        
        # Verify collision handler initialization
        assert isinstance(game._collision, Collision)
        
        # Verify default screen dimensions
        assert game._screen_width == 800
        assert game._screen_height == 600
        assert game._cell_size == 20
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a snake at a known position
        snake = Snake(initial_position=(100, 100), initial_length=3)
        
        # Get initial body
        initial_body = snake.get_body()
        assert len(initial_body) == 3
        
        # Move the snake
        snake.move()
        
        # Check that the body has updated correctly
        new_body = snake.get_body()
        assert len(new_body) == 3  # Length should remain the same without growth
        
        # Check that the head has moved one cell to the right (default direction)
        expected_head = (120, 100)  # 100 + 20 (cell size) = 120
        actual_head = snake.get_head()
        assert actual_head == expected_head
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation logic."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a snake and food
        snake = Snake(initial_position=(100, 100), initial_length=1)
        food = Food(screen_width=800, screen_height=600, cell_size=20)
        
        # Generate food
        food.generate_food(snake.get_body())
        
        # Check that food was generated
        assert not food.is_eaten()
        
        # Check that food position is valid
        pos = food.get_position()
        assert isinstance(pos, tuple)
        assert len(pos) == 2
        assert pos[0] % 20 == 0  # Should be aligned to cell size
        assert pos[1] % 20 == 0  # Should be aligned to cell size
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Test collision with food
        snake_head = (100, 100)
        food_position = (100, 100)
        collision = Collision()
        
        result = Collision.check_collision_with_food(snake_head, food_position)
        assert result is True
        
        # Test collision with walls
        result = Collision.check_collision_with_walls(
            snake_head, 
            screen_width=800, 
            screen_height=600, 
            cell_size=20
        )
        assert result is False  # Within bounds
        
        # Test collision with self (simple case)
        snake_body = [(100, 100), (80, 100), (60, 100)]
        result = Collision.check_collision_with_self(snake_body)
        assert result is False  # No collision
        
        # Test collision with self (with collision)
        snake_body_with_collision = [(100, 100), (80, 100), (100, 100)]
        result = Collision.check_collision_with_self(snake_body_with_collision)
        assert result is True  # Head collides with body
        
    finally:
        pygame.quit()


def test_runtime_wiring():
    """Test that all modules can be imported and connected correctly."""
    # This test ensures that the imports work and modules can be wired together
    
    # Import all modules that should be available
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances to ensure they work together
    game = Game()
    snake = Snake(initial_position=(100, 100))
    food = Food(screen_width=800, screen_height=600)
    collision = Collision()
    
    # Verify that all objects were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that the modules can be used together
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    
    # Verify that the core methods exist
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'change_direction')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_collision_with_food')
    assert hasattr(collision, 'check_collision_with_walls')
    assert hasattr(collision, 'check_collision_with_self')