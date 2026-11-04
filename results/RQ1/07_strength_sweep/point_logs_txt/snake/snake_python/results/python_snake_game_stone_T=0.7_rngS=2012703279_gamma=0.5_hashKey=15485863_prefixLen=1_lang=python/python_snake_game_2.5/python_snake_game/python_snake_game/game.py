"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class handles the game loop, input processing, update logic,
    and rendering of the game state.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game constants
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Game state
        self._snake = Snake((self._grid_width // 2 * segment_size,
                           self._grid_height // 2 * segment_size),
                          segment_size)
        self._food = Food(grid_width, grid_height, segment_size)
        self._collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state variables
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles input events, updates game state, and renders
        the game display until the game ends.
        """
        # Initial food placement
        self._food.generate_food(self._snake.body)
        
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
            self._update()
            
            # Render game state
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Display final score
        print(f"Game Over! Final Score: {self._score}")
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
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
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking collisions, and handling
        food consumption.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake.head, 
                                               self._food.position):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food(self._snake.body)
            self._score += 10
        
        # Check for wall collision
        if self._collision.check_wall_collision(self._snake.head):
            self._game_over = True
            return
        
        # Check for self collision
        if self._collision.check_self_collision(self._snake.head, 
                                               self._snake.body):
            self._game_over = True
            return
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(self._screen, (0, 255, 0), 
                            pygame.Rect(segment[0], segment[1], 
                                      self._segment_size, self._segment_size))
        
        # Draw food
        pygame.draw.rect(self._screen, (255, 0, 0), 
                        pygame.Rect(self._food.position[0], self._food.position[1], 
                                  self._segment_size, self._segment_size))
        
        # Update display
        pygame.display.flip()