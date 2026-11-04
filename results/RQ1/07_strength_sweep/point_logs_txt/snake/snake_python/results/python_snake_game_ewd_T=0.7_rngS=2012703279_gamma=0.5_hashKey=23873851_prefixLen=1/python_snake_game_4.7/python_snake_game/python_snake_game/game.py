"""
Game orchestration module for the Snake game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, collision detection, and game state.
"""

import pygame
from typing import Tuple, Dict, Any
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the Snake game lifecycle.
    
    This class manages the game state, coordinates between snake, food,
    and collision detection components, and controls the game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, cell_size: int = 30):
        """
        Initialize the Game with specified grid dimensions and cell size.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating game result ("success" or "error")
        """
        try:
            # Initialize pygame
            pygame.init()
            
            # Create display
            screen = pygame.display.set_mode(
                (self._grid_width * self._cell_size, 
                 self._grid_height * self._cell_size)
            )
            pygame.display.set_caption("Snake Game")
            
            # Clock for controlling game speed
            clock = pygame.time.Clock()
            
            # Main game loop
            running = True
            while running and not self._game_over:
                # Handle events
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        running = False
                    elif event.type == pygame.KEYDOWN:
                        self._handle_keydown(event.key)
                
                # Update game state
                self._update_state()
                
                # Render everything
                self._render(screen)
                
                # Control game speed
                clock.tick(10)  # 10 FPS
                
            # Clean up
            pygame.quit()
            return "success"
            
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to change snake direction.
        
        Args:
            key: The pressed key
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in key_directions:
            self._snake.change_direction(key_directions[key])
    
    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check collisions
        collisions = self._collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle collisions
        if collisions['snake_self_collision'] or collisions['boundary_collision']:
            self._game_over = True
        elif collisions['food_consumption']:
            # Snake ate food
            self._snake.grow()
            self._score += 10
            self._food.generate_food(self._snake.segments)
    
    def _render(self, screen) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render on
        """
        # Fill background
        screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green segments
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Update display
        pygame.display.flip()