"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, input processing, updating game state,
    and rendering the game elements.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells (default: 20).
            grid_height: Height of the game grid in cells (default: 15).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Initialize game objects
        initial_snake_position = [(10, 7), (9, 7), (8, 7)]  # Three-segment snake
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        
        # Game constants
        self._cell_size = 30  # Size of each cell in pixels
        self._screen_width = grid_width * self._cell_size
        self._screen_height = grid_height * self._cell_size
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop including input processing,
        game state updates, and rendering.
        """
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_input(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.display.quit()
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input to change snake direction.
        
        Args:
            key: The pressed key code.
        """
        # Map keys to directions
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key is pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption, and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_wall_collision(self._snake, self._grid_width, self._grid_height) or
            Collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check for food collision
        if Collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on.
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            x, y = segment
            rect = pygame.Rect(x * self._cell_size, y * self._cell_size, 
                              self._cell_size, self._cell_size)
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake segments
        
        # Draw the food
        food_x, food_y = self._food.position
        food_rect = pygame.Rect(food_x * self._cell_size, food_y * self._cell_size,
                               self._cell_size, self._cell_size)
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Update the display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score as an integer.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over