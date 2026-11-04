"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing,
and coordination between game entities.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_snake_speed: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake and food segment in pixels
            initial_snake_speed: Initial speed of the snake in segments per second
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._snake_speed = initial_snake_speed
        
        # Create game entities
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(
            grid_width=screen_width // segment_size,
            grid_height=screen_height // segment_size,
            segment_size=segment_size
        )
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game state
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the game.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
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
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(self._snake_speed)
        
        # Clean up
        pygame.display.quit()
        pygame.quit()
        
        return "game_over" if self._game_over else "quit"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in directions:
            self._snake.change_direction(directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        if not self._game_over:
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            head_pos = self._snake.head
            snake_segments = self._snake.segments
            
            # Wall collision
            if Collision.check_wall_collision(
                head_pos, 
                self._screen_width, 
                self._screen_height, 
                self._segment_size
            ):
                self._game_over = True
                return
            
            # Self collision
            if Collision.check_self_collision(snake_segments):
                self._game_over = True
                return
            
            # Food collision
            if Collision.check_food_collision(
                head_pos,
                self._food.position,
                self._segment_size
            ):
                # Grow snake and increase score
                self._snake.grow()
                self._score += 1
                
                # Generate new food
                self._food.generate_food(snake_segments)
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            segment_rect = self._snake.get_rect(segment)
            pygame.draw.rect(self._screen, (0, 255, 0), segment_rect)
        
        # Draw food
        food_rect = self._food.get_rect()
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()