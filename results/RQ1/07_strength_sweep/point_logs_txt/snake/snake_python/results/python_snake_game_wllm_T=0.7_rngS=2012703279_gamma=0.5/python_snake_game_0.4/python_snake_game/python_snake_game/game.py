"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities like Snake, Food, and Collision.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, processes user input,
    updates game entities, and handles the game loop.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_size: Dimensions of the game grid (width, height)
            initial_snake_position: Starting position of the snake
            screen_size: Size of the game window (width, height)
        """
        self._grid_size = grid_size
        self._screen_size = screen_size
        
        # Initialize game entities
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize Pygame
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(self._snake.segments)
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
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
    
    def _handle_input(self) -> None:
        """
        Process user input for snake direction changes.
        
        Handles keyboard input to change the snake's movement direction.
        """
        keys = pygame.key.get_pressed()
        current_direction = self._snake.direction
        
        # Determine new direction based on key presses
        new_direction = current_direction
        if keys[pygame.K_UP] and current_direction != (0, 1):
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN] and current_direction != (0, -1):
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT] and current_direction != (1, 0):
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT] and current_direction != (-1, 0):
            new_direction = (1, 0)
        
        # Update snake direction if it changed
        if new_direction != current_direction:
            self._snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption,
        collision detection, and score updates.
        """
        # Move the snake
        self._snake.move()
        
        # Check if snake ate food
        if self._snake.head == self._food.position:
            self._snake.grow()
            self._score += 10
            self._food.generate_food(self._snake.segments)
        
        # Check for collisions
        if self._collision.check_collision(self._snake.head, self._snake.segments):
            self._game_over = True
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, and score on the game window.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 20, 20)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow, handling input, updating state,
        rendering graphics, and managing game termination.
        
        Returns:
            String indicating the game result ("game_over" or "quit")
        """
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return "game_over"
        else:
            return "quit"
    
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The Snake instance used in this game
        """
        return self._snake
    
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The Food instance used in this game
        """
        return self._food
    
    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            The Collision instance used in this game
        """
        return self._collision