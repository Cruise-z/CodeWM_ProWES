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
    
    This class manages the game state, handles user input, updates
    game objects, and renders the game screen.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            window_width: The width of the game window in pixels
            window_height: The height of the game window in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._window_width = window_width
        self._window_height = window_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(window_width // 2, window_height // 2),
            segment_size=segment_size
        )
        self._food = Food(segment_size=segment_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        This method processes keyboard events to update the snake's
        intended direction, preventing 180-degree turns.
        """
        keys = pygame.key.get_pressed()
        
        # Determine new direction based on pressed keys
        if keys[pygame.K_UP]:
            self._snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self._snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self._snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food generation, and
        collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_wall_collision(self._snake, 
                                               (self._window_width, self._window_height)):
            self._game_over = True
            return
            
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and increase score
            self._snake.grow()
            self._score += 1
            
            # Generate new food
            self._food.generate_food(
                (self._window_width, self._window_height),
                self._snake.segments
            )

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        if self._food.generated:
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], 
                          self._segment_size, self._segment_size)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            screen.blit(game_over_text, (self._window_width//2 - 150, self._window_height//2 - 36))

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the pygame window and runs the game loop
        until the user closes the window or the game ends.
        """
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        screen = pygame.display.set_mode((self._window_width, self._window_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(
            (self._window_width, self._window_height),
            self._snake.segments
        )
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render(screen)
            
            # Update the display
            pygame.display.flip()
            
            # Control the frame rate
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()