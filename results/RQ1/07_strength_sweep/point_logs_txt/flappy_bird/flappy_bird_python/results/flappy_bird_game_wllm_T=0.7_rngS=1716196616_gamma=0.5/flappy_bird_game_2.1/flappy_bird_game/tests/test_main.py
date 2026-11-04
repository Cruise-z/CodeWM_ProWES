"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that Game initializes correctly with given parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization_and_reset():
    """Test Bird initialization and reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test reset
    bird.reset(x=50, y=200)
    assert bird.x == 50
    assert bird.y == 200
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse is -8.0
    
    # Second flap should apply impulse again
    bird.flap()
    assert bird.vy == -16.0  # -8.0 + (-8.0)


def test_bird_apply_gravity():
    """Test Bird apply_gravity functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.5


def test_bird_update_position():
    """Test Bird update_position functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0  # 300 + 2.0
    
    # Update again
    bird.update_position()
    assert bird.y == 304.0  # 302 + 2.0


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe move functionality."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 197.0  # 200 - 3.0
    
    # Move again
    pipe.move(-3.0)
    assert pipe.x == 194.0  # 197 - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap_bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 125.0  # gap_y - gap_size/2 = 250 - 75
    assert gap_bottom == 375.0  # gap_y + gap_size/2 = 250 + 75


def test_pipe_body_regions():
    """Test Pipe body_regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region
    assert upper_rect[0] == 200  # x
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 250  # right (x + width)
    assert upper_rect[3] == 125  # bottom (gap_top)
    
    # Lower pipe region
    assert lower_rect[0] == 200  # x
    assert lower_rect[1] == 375  # top (gap_bottom)
    assert lower_rect[2] == 250  # right (x + width)
    assert lower_rect[3] == 600  # bottom (world_height)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles that don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Rectangles that touch but don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test Bird pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a pipe
    pipe = Pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    bird = Bird(x=125, y=100, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=125, y=400, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird = Bird(x=125, y=250, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird doesn't collide with pipe
    bird = Bird(x=200, y=300, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_step_with_no_pipes():
    """Test Game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially game should be running
    assert game.state == "running"
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == "running"
    
    # Bird should have moved due to gravity
    assert game.bird.y > 300


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Verify pipe was added
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_flap():
    """Test Game flap method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially bird should have zero velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Bird should now have negative velocity (upward)
    assert game.bird.vy == -8.0


def test_game_step_with_movement():
    """Test Game step with bird movement and pipe movement."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Store initial positions
    initial_bird_y = game.bird.y
    initial_pipe_x = game.pipes[0].x
    
    # Step the game
    game.step()
    
    # Bird should have moved down due to gravity
    assert game.bird.y > initial_bird_y
    
    # Pipe should have moved left
    assert game.pipes[0].x < initial_pipe_x


def test_game_scoring():
    """Test Game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 125  # Past pipe x=100
    game.bird.y = 250  # In gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1


def test_game_collision_detection():
    """Test Game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 125
    game.bird.y = 100  # Above gap, hits upper pipe
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    
    # Bird should be marked as collided
    assert game.bird.collided is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Make a move
    game.flap()
    game.step()
    
    # Verify state before reset
    assert game.score == 0
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 1
    
    # Reset
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    
    # Bird should be back at starting position
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Verify state structure
    assert "score" in state
    assert "game_over" in state
    assert "bird" in state
    assert "pipes" in state
    assert "world_width" in state
    assert "world_height" in state
    
    # Verify values
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["world_width"] == 400
    assert state["world_height"] == 600
    
    # Bird details
    bird_state = state["bird"]
    assert bird_state["x"] == 100
    assert bird_state["y"] == 300
    assert bird_state["vy"] == 0
    assert bird_state["alive"] is True
    assert bird_state["collided"] is False
    
    # Pipes details
    pipes_state = state["pipes"]
    assert len(pipes_state) == 1
    assert pipes_state[0]["x"] == 100
    assert pipes_state[0]["width"] == 50
    assert pipes_state[0]["gap_y"] == 250
    assert pipes_state[0]["gap_size"] == 150
    assert pipes_state[0]["active"] is True
    assert pipes_state[0]["scored"] is False