"""
Game orchestration module for the snake game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game lifecycle.
    
    This class manages the game state, including snake movement, food generation,
    and collision detection. It also handles the game loop and user input.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: List[Tuple[int, int]] = None):
        """
        Initialize the game with grid size and optional initial snake position.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
            initial_snake_position: Optional list of (x, y) coordinates for initial snake position
        """
        self._grid_width, self._grid_height = grid_size
        
        # Initialize game objects
        initial_position = initial_snake_position or [(10, 10), (9, 10), (8, 10)]
        self._snake = Snake(initial_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles game events, updates game state, and manages the display.
        
        Returns:
            String indicating the final game status
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Game clock
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    self._handle_input(event.key)
            
            # Update game state
            self._update_game_state()
            
            # Render game
            self._render(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return "Game Over"
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: Pygame key code
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle collisions
        if collision_type == "boundary" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)
    
    def _render(self, screen, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
            cell_size: Size of each cell in pixels
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (segment[0] * cell_size, segment[1] * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_pos = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_pos[0] * cell_size, food_pos[1] * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()