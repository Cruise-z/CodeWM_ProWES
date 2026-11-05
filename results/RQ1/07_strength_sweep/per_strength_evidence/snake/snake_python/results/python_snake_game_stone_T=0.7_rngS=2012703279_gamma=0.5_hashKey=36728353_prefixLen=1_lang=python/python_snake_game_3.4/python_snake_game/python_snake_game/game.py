"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, and coordination between game entities.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the overall game flow and state management.
    
    This class manages the game loop, input handling, and coordination
    between the snake, food, and collision detection systems.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 initial_snake_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the game with specified screen size and snake start position.
        
        Args:
            screen_size: Tuple of (width, height) for the game window
            initial_snake_position: Tuple of (x, y) for the snake's starting head position
        """
        self._screen_size = screen_size
        self._clock = pygame.time.Clock()
        self._running = True
        
        # Initialize game entities
        self._snake = Snake(initial_snake_position)
        self._food = Food()
        self._collision = Collision(screen_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Setup pygame display
        pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")

    def _handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                if self._game_over and event.key == pygame.K_SPACE:
                    # Restart game if space is pressed after game over
                    self._restart_game()
                elif not self._game_over:
                    # Handle direction changes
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
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        food_position = self._food.position
        
        # Check food collision
        if self._collision.check_food_collision(snake_head, food_position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
        # Check boundary collision
        if self._collision.check_boundary_collision(snake_head):
            self._game_over = True
            
        # Check self collision
        if self._collision.check_self_collision(self._snake.segments):
            self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, score, and game over message.
        """
        screen = pygame.display.get_surface()
        screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw food
        food_pos = self._food.position
        food_size = self._food.get_segment_size()
        pygame.draw.rect(screen, (255, 0, 0), 
                        pygame.Rect(food_pos[0], food_pos[1], food_size, food_size))
        
        # Draw snake
        segment_size = self._snake.get_segment_size()
        for segment in self._snake.segments:
            pygame.draw.rect(screen, (0, 255, 0),
                            pygame.Rect(segment[0], segment[1], segment_size, segment_size))
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, 
                                                            self._screen_size[1]//2 - 30))
            restart_rect = restart_text.get_rect(center=(self._screen_size[0]//2, 
                                                       self._screen_size[1]//2 + 30))
            
            screen.blit(game_over_text, game_over_rect)
            screen.blit(restart_text, restart_rect)
            
        pygame.display.flip()

    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake = Snake()
        self._food.generate_food()
        self._score = 0
        self._game_over = False

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the outcome of the game ("quit" or "game_over")
        """
        while self._running:
            self._handle_input()
            self._update_game_state()
            self._render()
            self._clock.tick(10)  # Control game speed
            
        return "quit" if not self._running else "game_over"