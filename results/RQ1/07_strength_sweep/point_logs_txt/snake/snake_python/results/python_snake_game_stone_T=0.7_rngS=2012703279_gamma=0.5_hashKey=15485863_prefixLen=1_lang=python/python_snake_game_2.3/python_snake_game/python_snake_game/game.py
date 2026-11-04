"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the game loop.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of horizontal grid segments
            grid_height: Number of vertical grid segments
            segment_size: Size of each grid segment in pixels
            initial_snake_position: Initial position of the snake's head
        """
        # Game constants
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(initial_snake_position, segment_size)
        self._food = Food(grid_width, grid_height, segment_size)
        self._collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles game events, updates game state, and renders
        the game display until the game ends.
        """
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
            
            # Render game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Display final score
        print(f"Game Over! Final Score: {self._score}")
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to change snake direction.
        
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
        Update game state for one frame.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        snake_body = self._snake.body
        
        # Check wall collision
        if self._collision.check_wall_collision(snake_head):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(snake_body):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(snake_head, self._food.position):
            # Grow snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(snake_body)
    
    def _render(self) -> None:
        """
        Render the game display.
        
        This method draws the snake, food, and score on the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game has ended, False otherwise
        """
        return self._game_over
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score