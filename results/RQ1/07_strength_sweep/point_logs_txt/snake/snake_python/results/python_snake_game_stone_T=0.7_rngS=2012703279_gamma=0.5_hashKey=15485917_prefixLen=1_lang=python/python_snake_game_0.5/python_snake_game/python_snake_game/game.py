"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self._food = Food(segment_size)
        self._collision = Collision()
        
        # Initialize Pygame display
        pygame.display.set_mode((screen_width, screen_height))
        
        # Game state
        self._game_over = False
        self._score = 0

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to update the snake's intended direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption, and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        boundaries = (self._screen_width, self._screen_height)
        
        # Check boundary collision
        if self._collision.check_boundary_collision(self._snake, boundaries):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(boundaries, self._snake.segments)

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling input, updating game state,
        and rendering the game screen.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(
            (self._screen_width, self._screen_height),
            self._snake.segments
        )
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle user input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control frame rate
            clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    break
                    
        return "game_over" if self._game_over else "quit"

    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, and score on the game display.
        """
        # Fill screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        if not self._food.is_eaten():
            pygame.draw.rect(
                pygame.display.get_surface(),
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], 
                           self._segment_size, self._segment_size)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        pygame.display.get_surface().blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()